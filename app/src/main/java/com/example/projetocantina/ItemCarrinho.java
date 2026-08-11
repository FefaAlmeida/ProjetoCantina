package com.example.projetocantina;

import java.io.Serializable;

/**
 * Um produto dentro do carrinho, com a quantidade escolhida e os adicionais
 * marcados na tela de detalhes (ex.: "Bacon extra, Ovo frito").
 */
public class ItemCarrinho implements Serializable {

    private final Produto produto;
    private final String adicionais;
    private final double precoAdicionais;
    private int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        this(produto, quantidade, "", 0d);
    }

    public ItemCarrinho(Produto produto, int quantidade, String adicionais, double precoAdicionais) {
        this.produto = produto;
        this.quantidade = Math.max(1, quantidade);
        this.adicionais = adicionais == null ? "" : adicionais;
        this.precoAdicionais = precoAdicionais;
    }

    public Produto getProduto() {
        return produto;
    }

    public String getNome() {
        return produto.getNome();
    }

    /** Mostra os adicionais quando existirem; senão, a descrição do produto. */
    public String getDescricao() {
        return adicionais.isEmpty() ? produto.getDescricao() : adicionais;
    }

    public String getAdicionais() {
        return adicionais;
    }

    public int getImagem() {
        return produto.getImagem();
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = Math.max(1, quantidade);
    }

    /** Preço de uma unidade, já somando os adicionais. */
    public double getPrecoUnitario() {
        return produto.getPreco() + precoAdicionais;
    }

    public double getSubtotal() {
        return getPrecoUnitario() * quantidade;
    }

    public String getSubtotalFormatado() {
        return Moeda.formatar(getSubtotal());
    }

    /**
     * Dois itens se agrupam no carrinho quando são o mesmo produto com os
     * mesmos adicionais — assim pedir a coxinha duas vezes vira quantidade 2,
     * e não duas linhas repetidas.
     */
    public boolean mesmoItem(ItemCarrinho outro) {
        return outro != null
                && produto.getId() == outro.produto.getId()
                && adicionais.equals(outro.adicionais);
    }
}
