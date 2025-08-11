package br.com.bibliotecaDigital.service;

import br.com.bibliotecaDigital.core.Leitores;
import br.com.bibliotecaDigital.repository.LeitoresRepository;
import br.com.bibliotecaDigital.repository.LivrosRepository;

import java.util.List;
import java.util.Scanner;


public class LeitoresService {
    private LeitoresRepository leitoresRepository;

    public LeitoresService(LeitoresRepository leitoresRepository){
        this.leitoresRepository = leitoresRepository;
    }

    public void CriarLeitor(String nome, String cpf, String telefone){
        Leitores validarCpf = leitoresRepository.acharCpf(cpf);
        if (validarCpf == null) {
            leitoresRepository.criar(nome, cpf, telefone);
            System.out.println("Cliente criado com sucesso! ");
        }
    }

    public List<Leitores> MostrarClientes() {
        return leitoresRepository.listarClientes();
    }

    public Leitores acharCliente(String cpf){
        return leitoresRepository.acharCpf(cpf);
    }

    public String mudarNome(String cpf, String novoNome){
        Leitores cliente = leitoresRepository.acharCpf(cpf);

        if (cliente != null){
            cliente.setNome(novoNome);

            leitoresRepository.salvar(cliente);

            return "Nome alterado com sucesso! ";
        }

        return "Este cpf não foi encontrado no nosso sistema";

    }

    public String mudarCpf(String cpf, String novoCpf){
        Leitores cliente = leitoresRepository.acharCpf(cpf);

        if(cliente != null){
            Leitores validarCpf = leitoresRepository.acharCpf(novoCpf);
            if(validarCpf == null){
                cliente.setCpf(novoCpf);
                leitoresRepository.salvar(cliente);

                return "Novo cpf salvo com sucesso! ";
            }
        }

        return null;
    }

    public String mudarTelefone(String cpf, String novoTelefone){
        Leitores cliente = leitoresRepository.acharCpf(cpf);
        if (cliente != null){
            cliente.setTelefone(novoTelefone);
            leitoresRepository.salvar(cliente);
            return "Novo telefone salvo com sucesso! ";
        }

        return null;
    }

    public String removerCliente(String cpf){
        Leitores cliente = leitoresRepository.acharCpf(cpf);

        if(cliente != null){
            leitoresRepository.removerLeitor(cliente.getCpf());
            return "Cliente removido com sucesso! ";

        }
        return null;
    }



}
