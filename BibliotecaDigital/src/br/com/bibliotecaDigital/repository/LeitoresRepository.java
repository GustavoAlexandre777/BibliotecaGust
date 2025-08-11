package br.com.bibliotecaDigital.repository;

import br.com.bibliotecaDigital.core.Leitores;
import br.com.bibliotecaDigital.core.Livros;
import br.com.bibliotecaDigital.ui.LeitoresUI;
import br.com.bibliotecaDigital.util.GerenciadorDeArquivos;
import java.util.stream.Collectors;

import java.util.ArrayList;
import java.util.List;


public class LeitoresRepository {
    private List<Leitores> leitor = new ArrayList<>();
    private static final String nomeArquivo = "Leitor.txt";

    public LeitoresRepository(){
        carregarDados();
    }



    public void criar(String nome, String cpf, String telefone){
        Leitores l = new Leitores(nome, cpf, telefone);
        leitor.add(l);
    }

    public List<Leitores> listarClientes(){
            return leitor;
    }

    public Leitores acharCpf(String cpf){
        for (Leitores le: leitor){
            if (le.getCpf().trim().equalsIgnoreCase(cpf.trim())){
                return le;
            }
        }
        return null;
    }

    public void salvar(Leitores leitorParaSalvar){
        for(int i =0; i < this.leitor.size(); i+= 1 ){
            if (this.leitor.get(i).getCpf().trim().equalsIgnoreCase(leitorParaSalvar.getCpf().trim())){
                this.leitor.set(i, leitorParaSalvar);
                return;
            }
        }
    }


    public boolean removerLeitor(String cpf){
        return leitor.removeIf(l -> l.getCpf().equalsIgnoreCase(cpf) );
    }

    public void carregarDados(){
        List<String> dados = GerenciadorDeArquivos.carregar("Leitor.txt");
        leitor.clear();

        for (String linha: dados){

            String[] partes = linha.split(",");

            if(partes.length == 3){
                try{
                    String nome = partes[0];
                    String cpf = partes[1];
                    String telefone = partes[2];

                    leitor.add(new Leitores(nome, cpf, telefone));
                } catch (NumberFormatException e){
                    System.err.println("Erro ao converter dados numéricos no arquivo de leitores: " + linha);
                }
            }
        }


        }

        public void salvarLeitor(){
            List<String> dados = leitor.stream()
                    .map(leitores -> leitores.getNome() + "," + leitores.getCpf() + "," + leitores.getTelefone())
                    .collect(Collectors.toList());

            GerenciadorDeArquivos.salvar("Leitor.txt", dados);
        }

    }


