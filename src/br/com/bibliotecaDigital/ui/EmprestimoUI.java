package br.com.bibliotecaDigital.ui;

import br.com.bibliotecaDigital.repository.EmprestimoRepository;
import br.com.bibliotecaDigital.service.EmprestimoService;

import java.util.Scanner;

public class EmprestimoUI {
    public static void MainEmprestimo(Scanner teclado, EmprestimoService em, EmprestimoRepository er) {

        int opcao;
        String cpf;
        int isbn;
        int id;


        do {
            System.out.println("===== Empréstimos =====");
            System.out.print("[1] Realizar empréstimo \n" +
                    "[2] Devolver Livro \n" +
                    "[3] Ver livros emprestado por leitor \n" +
                    "[4] Listar todos os empréstimos ativos \n" +
                    "[0] Voltar \n" +
                    "Digite a opção desejada: ");
            opcao = teclado.nextInt();
            teclado.nextLine();
            switch (opcao) {
                case 1:
                    System.out.print("Digite o cpf do cliente: ");
                    cpf = teclado.nextLine();
                    System.out.print("Digite o isbn do livro a ser emprestado: ");
                    isbn = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println(em.realizarEmprestimo(cpf, isbn));
                    break;
                case 2:
                    System.out.println("Digite o id do empréstimo: ");
                    id = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println(em.devolucao(id));
                    break;
                case 3:
                    System.out.println("Digite o cpf do Cliente: ");
                    cpf = teclado.nextLine();
                    if (em.livrosCliente(cpf) != null){
                        System.out.println("==== Empréstimos ====");
                        System.out.println(em.livrosCliente(cpf));
                    } else {
                        System.out.println("Este cpf não está cadastrado no sistema! ");
                    }
                    break;
                case 4:
                    System.out.println("==== Todos empréstimos ====");
                    System.out.println(em.listarEmprestimos());
                    break;
                case 0:
                    er.salvarEmprestimo();
                    System.out.println("Voltando....");
                    break;
                default:
                    System.out.println("Opção inválida tente novamente! ");

            }

        } while (opcao != 0);
    }
}
