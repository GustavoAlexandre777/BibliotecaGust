package br.com.bibliotecaDigital.repository;

import br.com.bibliotecaDigital.core.Livros;
import br.com.bibliotecaDigital.util.GerenciadorDeArquivos;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class LivrosRepository {

    private List<Livros> livros = new ArrayList<>();
    private List<Integer> ISBN = new ArrayList<>();
    private static final String nomeArquivo = "Livros.txt";


    public LivrosRepository(){
        carregarLivros();
    }


    public void criar(String titulo, String autor, int ano, int quantidadeExemplares){
        int novoIsbn = gerarIsbnUnico();
        Livros l = new Livros(titulo, autor, ano, novoIsbn, quantidadeExemplares);
        livros.add(l);
        ISBN.add(novoIsbn);
    }


    public int gerarIsbnUnico() {
        int isbnGerado;
        do {
            isbnGerado = (int) (Math.random() * 999999999);
        } while (ISBN.contains(isbnGerado));
        ISBN.add(isbnGerado);
        return isbnGerado;
    }

    public List<Livros> ListarLivro() {
        return livros;
    }

    public Livros acharIsbn(int isbn) {
        for (Livros l : livros) {
            if (l.getIsbn() == isbn) {
                return l;
            }
        }
        return null;
    }

    public boolean removedorIsbn(int isbn) {
        return livros.removeIf(l -> l.getIsbn() == isbn);
    }

    public void salvar(Livros SalvarDados){
        for(int i = 0; i < this.livros.size(); i += 1){
            if(this.livros.get(i).getIsbn() == SalvarDados.getIsbn()){
                this.livros.set(i, SalvarDados);
                return;
            }
        }
        this.livros.add(SalvarDados);
    }

    public void salvarLivros(){
        List<String> dados =  livros.stream()
                .map(livro -> livro.getTitulo() + "," + livro.getAutor() + "," +livro.getAno() + "," + livro.getIsbn() + "," + livro.getQuantidadeExemplares())
                .collect(Collectors.toList());


        GerenciadorDeArquivos.salvar("Livros.txt", dados);
    }

    public void carregarLivros(){
        List<String> dados = GerenciadorDeArquivos.carregar("Livros.txt");

        livros.clear();
        ISBN.clear();

        for (String linha: dados){

            String[] partes = linha.split(",");

            if (partes.length == 5){
                try{
                    String titulo = partes[0];
                    String autor = partes[1];
                    int ano = Integer.parseInt(partes[2]);
                    int isbn = Integer.parseInt(partes[3]);
                    int quantidade = Integer.parseInt(partes[4]);

                    livros.add(new Livros(titulo, autor, ano,  isbn, quantidade));
                    ISBN.add(isbn);

                } catch (NumberFormatException e) {
                    System.err.println("Erro ao converter dados numéricos no arquivo de livros: " + linha);
                }
            }
        }
    }

}