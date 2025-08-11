package br.com.bibliotecaDigital.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class GerenciadorDeArquivos {

    public static void salvar(String nomeArquivo, List<String> dados){
        try (FileWriter  leitor = new FileWriter(nomeArquivo)){
            for (String linha : dados){
                leitor.write(linha + '\n');
            }
        } catch (IOException e){
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage() + nomeArquivo);
            e.printStackTrace();
        }

    }

    public static List< String> carregar(String nomeArquivo){
        List<String> dados = new ArrayList<>();
        try (Scanner arquivosSalvos = new Scanner(new File(nomeArquivo))){
            while (arquivosSalvos.hasNextLine()){
                dados.add(arquivosSalvos.nextLine());
            }
        } catch (IOException e){
            System.out.println("Arquivo não encontrado ou erro na leitura: " + e.getMessage() + nomeArquivo);
        }
        return dados;
    }

}
