package com.example.projetocantina;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProdutoAdapter extends RecyclerView.Adapter<ProdutoViewHolder> {

    /** Toque no card abre os detalhes; toque no "+" joga direto no carrinho. */
    public interface OnProdutoClickListener {
        void onProdutoClick(Produto produto);

        void onAdicionarClick(Produto produto);
    }

    /** Lista completa da categoria — nunca é alterada, serve de base para a busca. */
    private final List<Produto> listaCompleta;
    /** O que está de fato na tela no momento. */
    private final List<Produto> listaVisivel;
    private final OnProdutoClickListener listener;

    public ProdutoAdapter(List<Produto> listaProdutos, OnProdutoClickListener listener) {
        this.listaCompleta = new ArrayList<>(listaProdutos);
        this.listaVisivel = new ArrayList<>(listaProdutos);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProdutoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_produto, parent, false);
        return new ProdutoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProdutoViewHolder holder, int position) {
        Produto produto = listaVisivel.get(position);

        holder.txtNome.setText(produto.getNome());
        holder.txtDescricao.setText(produto.getDescricao());
        holder.txtPreco.setText(produto.getPrecoFormatado());
        holder.imgProduto.setImageResource(produto.getImagem());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onProdutoClick(produto);
            }
        });

        holder.btnAdicionar.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAdicionarClick(produto);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaVisivel.size();
    }

    /**
     * Filtra pelo texto digitado na busca, comparando nome e descrição.
     * Texto vazio devolve a lista inteira.
     */
    public void filtrar(String termo) {
        String busca = termo == null ? "" : termo.trim().toLowerCase(Locale.getDefault());

        listaVisivel.clear();
        if (busca.isEmpty()) {
            listaVisivel.addAll(listaCompleta);
        } else {
            for (Produto produto : listaCompleta) {
                boolean casaNome = produto.getNome().toLowerCase(Locale.getDefault()).contains(busca);
                boolean casaDescricao = produto.getDescricao().toLowerCase(Locale.getDefault()).contains(busca);
                if (casaNome || casaDescricao) {
                    listaVisivel.add(produto);
                }
            }
        }
        notifyDataSetChanged();
    }
}
