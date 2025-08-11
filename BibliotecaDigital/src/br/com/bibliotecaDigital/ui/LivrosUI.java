package br.com.bibliotecaDigital.ui;

import br.com.bibliotecaDigital.core.Livros;
import br.com.bibliotecaDigital.repository.LivrosRepository;
import br.com.bibliotecaDigital.service.LivrosService;

import java.util.ArrayList;
import java.util.Scanner;

public class LivrosUI {
    public static void MenuLivros(Scanner teclado, LivrosService l, LivrosRepository lr){


        System.out.println("==== Menu Livros ====");

        int opcao;
        String titulo;
        String autor;
        int anoPublicacao;
        int isbn;
        int quantidadeEx;


        do {
            System.out.print("[1] Cadastrar novo livro \n" +
                    "[2] Listar todos os livros \n" +
                    "[3] Buscar livro por titulo ou autor \n" +
                    "[4] Atualizar dados de um livro \n" +
                    "[5] Remover Livro \n" +
                    "[0] Voltar \n" +
                    "Selecione uma opção: ");

            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("==== Cadastrar Livro ====");
                    System.out.print("Titulo: ");
                    titulo = teclado.nextLine();
                    System.out.print("Autor: ");
                    autor = teclado.nextLine();
                    System.out.print("Ano publicação: ");
                    anoPublicacao = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("Quantidade exemplares: ");
                    quantidadeEx = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println(l.cadastrarLivro(titulo, autor, anoPublicacao, quantidadeEx));
                    break;
                case 2:
                    l.mostrarLivros();
                    break;
                case 3:
                    System.out.println("Digite o nome do autor ou do Livro: ");
                    autor = teclado.nextLine();
                    l.buscarLivro(autor);
                    break;
                case 4:
                    System.out.println("Oque deseja atualizar:  \n" +
                                       "[1] Titulo \n" +
                                       "[2] Autor  \n" +
                                       "[3] Ano de Publicação \n" +
                                       "[4] ISBN \n" +
                                       "[5] Quantidade Exemplares \n" +
                                       "Digite a opção desejada: ");
                    opcao = teclado.nextInt();
                    if (opcao >= 6){
                        System.out.println("Opção inválida, tente novamente! ");
                        break;
                    } else {
                        teclado.nextLine();
                        System.out.println("Digite o ISBN do livro: ");
                        isbn = teclado.nextInt();
                        teclado.nextLine();
                        l.atualizarLivro(isbn, teclado, opcao);
                        break;
                    }
                case 5:
                    System.out.println("Digite o ISBN do livro que deseja remover: ");
                    isbn = teclado.nextInt();
                    teclado.nextLine();
                    l.removerLivro(isbn);

                case 0:
                    lr.salvarLivros();
                    System.out.println("Voltando ao menu principal... ");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente! " );



            }

        } while (opcao != 0);


    }
}
