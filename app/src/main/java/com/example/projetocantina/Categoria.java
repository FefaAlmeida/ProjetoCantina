package com.example.projetocantina;

public class Categoria {
    private String titulo;
    private String descricao;
    private int imagemResId;

    public Categoria(String titulo, String descricao, int imagemResId) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.imagemResId = imagemResId;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getImagemResId() {
        return imagemResId;
    }
}