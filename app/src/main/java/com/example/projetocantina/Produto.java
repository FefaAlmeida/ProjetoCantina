package com.example.projetocantina;

import java.io.Serializable;

/**
 * Um item do cardápio.
 *
 * <p>O preço é {@code double} e não {@code String}: é ele que permite somar o
 * carrinho e calcular o total do pedido. A formatação em reais fica por conta
 * de {@link Moeda}.</p>
 */
public class Produto implements Serializable {

    private final int id;
    private final String nome;
    private final String descricao;
    private final double preco;
    private final int imagem;
    private final String categoria;

    public Produto(int id, String nome, String descricao, double preco, int imagem, String categoria) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.imagem = imagem;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    /** O mesmo preço já pronto para exibir, ex.: "R$ 7,00". */
    public String getPrecoFormatado() {
        return Moeda.formatar(preco);
    }

    public int getImagem() {
        return imagem;
    }

    public String getCategoria() {
        return categoria;
    }
}
