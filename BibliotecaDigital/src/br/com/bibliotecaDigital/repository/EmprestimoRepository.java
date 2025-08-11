package br.com.bibliotecaDigital.repository;


import br.com.bibliotecaDigital.core.Emprestimo;
import br.com.bibliotecaDigital.core.Leitores;
import br.com.bibliotecaDigital.core.Livros;
import br.com.bibliotecaDigital.util.GerenciadorDeArquivos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class EmprestimoRepository {

    public List<Emprestimo> le = new ArrayList<>();
    private static final String nomeArquivo = "Emprestimo.txt";
    private final LeitoresRepository leitoresRepository;
    private final LivrosRepository livrosRepository;

    public EmprestimoRepository(LeitoresRepository leitoresRepository, LivrosRepository livrosRepository) {
        this.leitoresRepository = leitoresRepository;
        this.livrosRepository = livrosRepository;
        carregarDados();
    }


    public void criarEmprestimo(Leitores cpf, Livros isbn, LocalDate diaemprestimo, LocalDate devolucao){
        Emprestimo e = new Emprestimo(cpf, isbn, diaemprestimo, devolucao);
        le.add(e);
    }

    public Emprestimo buscarEmprestimo(int id){
        for (Emprestimo emprestimo: le){
            if (emprestimo.getIdEmprestimo() == id){
                return emprestimo;
            }
        }
        return null;
    }


    public boolean removerEmprestimo(int id){
        return le.removeIf(e -> e.getIdEmprestimo() == id);
    }

    public List<Emprestimo> listarEmprestimos(String cpf){
        List<Emprestimo> emprestimosDoLeitor = new ArrayList<>();
        for (Emprestimo e : le){
            if (e.getLeitor().getCpf().equalsIgnoreCase(cpf)){
               emprestimosDoLeitor.add(e);
            }
        }
        return emprestimosDoLeitor;
    }


    public List<Emprestimo> todosEmprestimos(){
        return le;
    }

    public void carregarDados(){
        List<String> dados = GerenciadorDeArquivos.carregar(nomeArquivo);
        le.clear();

        for(String linha : dados){
            String[] partes = linha.split(",");
            if (partes.length == 4){
                try {
                    String cpf = partes[0];
                    int isbn = Integer.parseInt(partes[1]);
                    Leitores leitorEncontrado = leitoresRepository.acharCpf(cpf);
                    Livros livroEncontrado = livrosRepository.acharIsbn(isbn);


                    if (leitorEncontrado != null && livroEncontrado != null) {

                        LocalDate diaemprestimo = LocalDate.parse(partes[2]);
                        LocalDate devolucao = LocalDate.parse(partes[3]);


                        le.add(new Emprestimo(leitorEncontrado, livroEncontrado, diaemprestimo, devolucao));
                    } else {
                        System.err.println("Leitor com CPF " + cpf + " não encontrado ao carregar empréstimo.");
                    }
                } catch (NumberFormatException e){
                    System.err.println("Erro ao converter ISBN para número: " + linha);
                } catch (Exception e){
                    System.err.println("Erro ao carregar dados do empréstimo: " + linha);
                }
            }
        }
    }

    public void salvarEmprestimo(){
        List<String> dados = le.stream()
                .map(emprestimo -> emprestimo.getLeitor().getCpf() + "," + emprestimo.getLivro().getIsbn() + "," + emprestimo.getDataemprestimo() + "," + emprestimo.getDataDevolucao())
                .collect(Collectors.toList());

        GerenciadorDeArquivos.salvar("Emprestimo.txt", dados);
    }

    public List<Emprestimo> getLe() {
        return le;
    }

    public void limparLista(){
        le.clear();
    }
}



