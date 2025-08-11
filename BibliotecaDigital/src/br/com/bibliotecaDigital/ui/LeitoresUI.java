package br.com.bibliotecaDigital.ui;

import br.com.bibliotecaDigital.repository.LeitoresRepository;
import br.com.bibliotecaDigital.service.LeitoresService;

import javax.swing.*;
import java.util.Scanner;

public class LeitoresUI {
    public static void menuLeitores(Scanner teclado, LeitoresService ls, LeitoresRepository lr) {

        int opcao;

        String nome;
        String cpf;
        String telefone;

        do {
            System.out.println("===== Menu Leitores =====");
            System.out.print("[1] Cadastrar novo Leitor \n" +
                    "[2] Listar Leitores \n" +
                    "[3] Buscar Leitor por nome ou CPF \n" +
                    "[4] Atualizar dados do leitor \n" +
                    "[5] Remover Leitor \n" +
                    "[0] Voltar \n" +
                    "Digite a opção desejada: ");
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do cliente: ");
                    nome = teclado.nextLine();
                    System.out.print("Digite o cpf do Cliente: ");
                    cpf = teclado.nextLine();
                    System.out.print("Digite O telefone do Cliente ( (dd)+número): ");
                    telefone = teclado.nextLine();
                    ls.CriarLeitor(nome, cpf, telefone);
                    break;
                case 2:
                    System.out.println("Leitores ");
                    System.out.println(ls.MostrarClientes());
                    break;
                case 3:
                    System.out.print("Digite o CPF do Cliente: ");
                    cpf = teclado.nextLine();
                    if (ls.acharCliente(cpf) != null) {
                        System.out.println(ls.acharCliente(cpf));
                    } else {
                        System.out.println("Este cpf não foi encontrado no nosso sistema");
                    }
                    break;
                case 4:
                    System.out.print("Oque deseja atualizar \n" +
                            "[1] Mudar Nome \n" +
                            "[2] Mudar cpf \n" +
                            "[3] Mudar telefone \n" +
                            "Digite a opção desejada: ");
                    opcao = teclado.nextInt();
                    teclado.nextLine();
                    if (opcao < 1 || opcao > 3) {
                        System.out.println("Opção inválida, tente novamente! ");
                    } else {
                        System.out.print("Digite o cpf do Cliente: ");
                        cpf = teclado.nextLine();
                        if (ls.acharCliente(cpf) != null) {
                            switch (opcao) {
                                case 1:
                                    System.out.print("Digite o novo nome do cliente: ");
                                    nome = teclado.nextLine();
                                    System.out.println(ls.mudarNome(cpf, nome));
                                    break;
                                case 2:
                                    System.out.println("Digite o novo cpf do Cliente: ");
                                    String novoCpf = teclado.nextLine();
                                    System.out.println(ls.mudarCpf(cpf, novoCpf));
                                    break;
                                case 3:
                                    System.out.println("Digite o novo telefone: ");
                                    telefone = teclado.nextLine();
                                    System.out.println(ls.mudarTelefone(cpf, telefone));
                                    break;
                            }
                        }

                    }
                    break;
                case 5:
                    System.out.println("Digite o cpf do cliente que deseja remover: ");
                    cpf = teclado.nextLine();

                    String resultadoConsulta = ls.removerCliente(cpf);

                    if ( resultadoConsulta == null){
                        System.out.println("Impossível remover esse cliente, porque este cpf não está cadastrado.");
                    } else {
                        System.out.println(resultadoConsulta);
                    }
                    break;
                case 0:
                    lr.salvarLeitor();
                    System.out.println("Voltando ao menu principal.... ");
            }

        } while (opcao != 0) ;
    }
}
