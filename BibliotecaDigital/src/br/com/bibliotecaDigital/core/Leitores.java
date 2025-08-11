package br.com.bibliotecaDigital.core;

public class Leitores {
    private String nome;
    private String cpf;
    private String telefone;

    public Leitores(String nome, String cpf, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
       return "Cliente: " + this.nome + " Cpf: " + this.cpf + " Contato: " + this.telefone;
    }
}
