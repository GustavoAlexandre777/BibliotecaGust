package br.com.bibliotecaDigital.service;

import br.com.bibliotecaDigital.core.Livros;
import br.com.bibliotecaDigital.repository.LivrosRepository;

import java.util.List;
import java.util.Scanner;

public class LivrosService {

    private LivrosRepository livrosRepository;

    public LivrosService(LivrosRepository livrosRepository){
        this.livrosRepository = livrosRepository;
    }

    public String cadastrarLivro(String titulo, String autor, int ano, int quantidadeExemplares) {
        if (ano <= 0 || quantidadeExemplares <= 0) {
            return "Erro! - você não pode digitar um valor negativo para criar Livros!";
        } else {
            livrosRepository.criar(titulo, autor, ano, quantidadeExemplares);
            List<Livros> livro = livrosRepository.ListarLivro();
            Livros ultimoLivro = livro.get(livro.size() - 1);

            return "Livro cadastrado com sucesso! ISBN: " + ultimoLivro.getIsbn();
        }
    }

    public void mostrarLivros() {
        for (Livros l : livrosRepository.ListarLivro()) {
            System.out.println(l);
        }
    }

    public void buscarLivro(String busca) {
        boolean achouLivro = false;
        for (Livros l : livrosRepository.ListarLivro()) {
            if (busca.trim().equalsIgnoreCase(l.getTitulo().trim()) || busca.trim().equalsIgnoreCase(l.getAutor().trim())) {
                System.out.println(l);
                achouLivro = true;
                break;
            }
        }
        if (!achouLivro) {
            System.out.println("Este livro ou autor não está registrado no sistema");
        }
    }

    public void atualizarLivro(int codigo, Scanner teclado, int opcao) {
        Livros livro = livrosRepository.acharIsbn(codigo);
        if (livro == null) {
            System.out.println("Livro com o código " + codigo + " não foi encontrado!");
            return;
        }

        switch (opcao) {
            case 1:
                System.out.println("Digite o novo nome do livro: ");
                String titulo = teclado.nextLine();
                livro.setTitulo(titulo);
                break;
            case 2:
                System.out.println("Digite o novo nome do autor: ");
                String autor = teclado.nextLine();
                livro.setAutor(autor);
                break;
            case 3:
                System.out.println("Digite o novo ano de publicação: ");
                int ano = teclado.nextInt();
                teclado.nextLine();
                if (ano >= 0) {
                    livro.setAno(ano);
                } else {
                    System.out.println("Ano inválido!");
                }
                break;
            case 4:
                int novoIsbn = livrosRepository.gerarIsbnUnico();
                System.out.println("O novo código do livro é " + novoIsbn);
                livro.setIsbn(novoIsbn);
                break;
            case 5:
                System.out.println("Digite a nova quantidade de exemplares: ");
                int qtd = teclado.nextInt();
                teclado.nextLine();
                if (qtd >= 0) {
                    livro.setQuantidadeExemplares(qtd);
                    System.out.println("Estoque atualizado com sucesso, quantidade atual: " + livro.getQuantidadeExemplares());
                } else {
                    System.out.println("Erro, não pode inserir um número negativo");
                }
                break;
            default:
                System.out.println("Essa opção não existe, tente novamente!");
        }
    }

    public void removerLivro(int id) {
        boolean removido = livrosRepository.removedorIsbn(id);
        if (removido) {
            System.out.println("Livro removido com sucesso!");
        } else {
            System.out.println("O ISBN que você procura não está registrado no sistema!");
        }
    }


    public void criarIsbn(){
        livrosRepository.gerarIsbnUnico();
    }
}