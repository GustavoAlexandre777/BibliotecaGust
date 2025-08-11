package br.com.bibliotecaDigital.service;

import br.com.bibliotecaDigital.core.Emprestimo;
import br.com.bibliotecaDigital.core.Leitores;
import br.com.bibliotecaDigital.core.Livros;
import br.com.bibliotecaDigital.repository.EmprestimoRepository;
import br.com.bibliotecaDigital.repository.LivrosRepository;
import br.com.bibliotecaDigital.repository.LeitoresRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.temporal.ChronoUnit;


public class EmprestimoService {

    private LeitoresRepository leitoresRepository;
    private LivrosRepository livrosRepository;
    private EmprestimoRepository emprestimoRepository;

    public EmprestimoService(LeitoresRepository leitoresRepository, LivrosRepository livrosRepositorty, EmprestimoRepository emprestimoRepository){
        this.leitoresRepository = leitoresRepository;
        this.livrosRepository = livrosRepositorty;
        this.emprestimoRepository = emprestimoRepository;
    }

    public String realizarEmprestimo(String cpf, int isbn){
        Leitores cliente = leitoresRepository.acharCpf(cpf);
        Livros livroEmprestar = livrosRepository.acharIsbn(isbn);
        if (cliente != null && livroEmprestar != null){
            if (livroEmprestar.getQuantidadeExemplares() >= 1){

                LocalDate diaEmprestimo = LocalDate.now();
                LocalDate diaDevolucao = calcularDevolucao(diaEmprestimo);

                emprestimoRepository.criarEmprestimo(cliente, livroEmprestar, diaEmprestimo, diaDevolucao);
                livroEmprestar.setQuantidadeExemplares(livroEmprestar.getQuantidadeExemplares() - 1);
                livrosRepository.salvar(livroEmprestar);

                return "Empréstimo realizado com sucesso!  ";
            }
        }
        return "Erro! - este cpf é inválido ou o livro não está disponível";
    }

    private LocalDate calcularDevolucao(LocalDate diaEmprestimo){
        return diaEmprestimo.plusMonths(1);
    }

    public String devolucao(int id){
        Emprestimo emp = emprestimoRepository.buscarEmprestimo(id);
        if (emp != null){
            emprestimoRepository.removerEmprestimo(id);
            return "Devolução realizada com sucesso! ";
        }
        return "Impossivel fazer esta devolução, este id não está sendo reconhecido no sistema";
    }

    public List<Emprestimo> livrosCliente(String cpf){
        Leitores cliente = leitoresRepository.acharCpf(cpf);
        if (cliente != null){
            return emprestimoRepository.listarEmprestimos(cpf);
        }
        return null;
    }

    public List<Emprestimo> listarEmprestimos(){
        return emprestimoRepository.todosEmprestimos();
    }

    public Map<String, Integer> contarEmprestimoPorCliente(){
        List<Emprestimo> todosEmprestimos = emprestimoRepository.todosEmprestimos();


        Map<String, Integer> contagemPorCliente = new HashMap<>();

        for(Emprestimo emprestimo: todosEmprestimos){
            String cpfCliente = emprestimo.getLeitor().getCpf();
            contagemPorCliente.put(cpfCliente, contagemPorCliente.getOrDefault(cpfCliente, 0) + 1);
        }

        return contagemPorCliente;

    }

    public List<Emprestimo> atrasoDevolucao(){
        List<Emprestimo> listaAtrasos = new ArrayList<>();
        LocalDate hoje = LocalDate.now();

        for (Emprestimo er: emprestimoRepository.todosEmprestimos()){
            if (er.getDataDevolucao().isBefore(hoje)){
                long tempoAtraso = ChronoUnit.DAYS.between(er.getDataDevolucao(), hoje);
                er.setTempoAtraso(tempoAtraso);
                listaAtrasos.add(er);
            }
        }
        return listaAtrasos;
    }


}




