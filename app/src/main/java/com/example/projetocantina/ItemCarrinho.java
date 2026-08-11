package com.example.projetocantina;

public class ItemCarrinho {

    private String nome;
    private String descricao;
    private String preco;
    private int imagem;
    private int quantidade;

    public ItemCarrinho(String nome, String descricao, String preco, int imagem, int quantidade) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.imagem = imagem;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPreco() {
        return preco;
    }

    public int getImagem() {
        return imagem;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}