package com.example.projetocantina;

import java.util.ArrayList;
import java.util.List;

/**
 * Carrinho do pedido em andamento, compartilhado entre as telas.
 *
 * <p>Como ainda não existe backend nem banco local, ele vive em memória: é o
 * suficiente para o cardápio, os detalhes, o carrinho e o pagamento
 * conversarem entre si dentro da mesma sessão. Quando houver persistência,
 * basta trocar o miolo desta classe.</p>
 */
public final class Carrinho {

    private static final Carrinho INSTANCIA = new Carrinho();

    private final List<ItemCarrinho> itens = new ArrayList<>();

    private Carrinho() {
    }

    public static Carrinho get() {
        return INSTANCIA;
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    /** Adiciona o item, agrupando com um igual que já esteja no carrinho. */
    public void adicionar(ItemCarrinho novo) {
        for (ItemCarrinho existente : itens) {
            if (existente.mesmoItem(novo)) {
                existente.setQuantidade(existente.getQuantidade() + novo.getQuantidade());
                return;
            }
        }
        itens.add(novo);
    }

    public void adicionar(Produto produto) {
        adicionar(new ItemCarrinho(produto, 1));
    }

    public void remover(int posicao) {
        if (posicao >= 0 && posicao < itens.size()) {
            itens.remove(posicao);
        }
    }

    public void limpar() {
        itens.clear();
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    /** Soma das quantidades — é o número que aparece no badge do carrinho. */
    public int getQuantidadeTotal() {
        int total = 0;
        for (ItemCarrinho item : itens) {
            total += item.getQuantidade();
        }
        return total;
    }

    public double getTotal() {
        double total = 0d;
        for (ItemCarrinho item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public String getTotalFormatado() {
        return Moeda.formatar(getTotal());
    }
}
