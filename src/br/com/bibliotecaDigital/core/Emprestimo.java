package br.com.bibliotecaDigital.core;

import java.time.LocalDate;

public class Emprestimo {
    private Leitores leitor;
    private Livros livro;
    private LocalDate dataemprestimo;
    private LocalDate dataDevolucao;
    private  int idEmprestimo;
    private long tempoAtraso;


    private static int gerarId = 1;

    public Emprestimo(Leitores leitor, Livros livro, LocalDate dataemprestimo, LocalDate dataDevolucao) {
        this.leitor = leitor;
        this.livro = livro;
        this.dataemprestimo = dataemprestimo;
        this.dataDevolucao = dataDevolucao;
        this.idEmprestimo = gerarId;
        gerarId += 1;
    }

    public Leitores getLeitor() {
        return leitor;
    }

    public void setLeitor(Leitores leitor) {
        this.leitor = leitor;
    }

    public Livros getLivro() {
        return livro;
    }

    public void setLivro(Livros livro) {
        this.livro = livro;
    }

    public LocalDate getDataemprestimo() {
        return dataemprestimo;
    }

    public void setDataemprestimo(LocalDate dataemprestimo) {
        this.dataemprestimo = dataemprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public int getIdEmprestimo() {
        return idEmprestimo;
    }

    public void setIdEmprestimo(int idEmprestimo) {
        this.idEmprestimo = idEmprestimo;
    }

    public long getTempoAtraso() {
        return tempoAtraso;
    }

    public void setTempoAtraso(long tempoAtraso) {
        this.tempoAtraso = tempoAtraso;
    }

    public String toString(){
        return "Id do emprestimo: " +this.idEmprestimo + " | " + " CPF: " +this.leitor.getCpf()  + "\n Isbn: " + this.livro.getIsbn() + " | " +
                " data de emprestimo: " + this.dataemprestimo + " data de Devolução: " + this.dataDevolucao;
    }


}
