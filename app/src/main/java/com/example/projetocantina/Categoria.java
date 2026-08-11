package com.example.projetocantina;

public class Categoria {

    private String titulo;
    private String subtitulo;
    private int iconeResId;

    public Categoria(String titulo, String subtitulo, int iconeResId) {
        this.titulo = titulo;
        this.subtitulo = subtitulo;
        this.iconeResId = iconeResId;
    }

    // MÉTODOS QUE ESTAVAM FALTANDO:
    public String getTitulo() {
        return titulo;
    }

    public String getSubtitulo() {
        return subtitulo;
    }

    public int getIconeResId() {
        return iconeResId;
    }
}