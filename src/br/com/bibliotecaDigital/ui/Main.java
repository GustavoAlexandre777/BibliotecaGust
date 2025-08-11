package br.com.bibliotecaDigital.ui;

import br.com.bibliotecaDigital.repository.EmprestimoRepository;
import br.com.bibliotecaDigital.repository.LeitoresRepository;
import br.com.bibliotecaDigital.repository.LivrosRepository;
import br.com.bibliotecaDigital.service.EmprestimoService;
import br.com.bibliotecaDigital.service.LeitoresService;
import br.com.bibliotecaDigital.service.LivrosService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LeitoresRepository leitoresRepository = new LeitoresRepository();
        LivrosRepository livrosRepository = new LivrosRepository();
        EmprestimoRepository emprestimoRepository = new EmprestimoRepository(leitoresRepository, livrosRepository);


        LeitoresService leitoresService = new LeitoresService(leitoresRepository);
        LivrosService livrosService = new LivrosService(livrosRepository);
        EmprestimoService emprestimoService = new EmprestimoService(leitoresRepository, livrosRepository, emprestimoRepository);


        Scanner teclado = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("==== Biblioteca Digital ====");

            System.out.print("[1] Livros \n" +
                    "[2] Leitores \n" +
                    "[3] Emprésimos \n" +
                    "[0] Sair \n" +
                    "Selecione a opção desejada: ");
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    LivrosUI.MenuLivros(teclado, livrosService, livrosRepository);
                    break;
                case 2:
                    LeitoresUI.menuLeitores(teclado, leitoresService, leitoresRepository);
                    break;
                case 3:
                    EmprestimoUI.MainEmprestimo(teclado, emprestimoService, emprestimoRepository);
                    break;
                case 0:
                    System.out.println("Saindo do sistema..... ");

                    break;
            }

        }  while (opcao != 0) ;
    }
}