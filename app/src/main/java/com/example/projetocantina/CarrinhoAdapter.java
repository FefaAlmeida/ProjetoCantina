package com.example.projetocantina;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CarrinhoAdapter extends RecyclerView.Adapter<CarrinhoViewHolder> {

    /** A tela do carrinho ouve isso para recalcular o total e o estado vazio. */
    public interface OnCarrinhoAlteradoListener {
        void onCarrinhoAlterado();

        void onItemRemovido(ItemCarrinho item);
    }

    private final List<ItemCarrinho> listaCarrinho;
    private final OnCarrinhoAlteradoListener listener;

    public CarrinhoAdapter(List<ItemCarrinho> listaCarrinho, OnCarrinhoAlteradoListener listener) {
        this.listaCarrinho = listaCarrinho;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CarrinhoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_carrinho, parent, false);
        return new CarrinhoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarrinhoViewHolder holder, int position) {
        ItemCarrinho item = listaCarrinho.get(position);

        holder.txtNomeCarrinho.setText(item.getNome());
        holder.txtDescricaoCarrinho.setText(item.getDescricao());
        holder.txtQuantidade.setText(String.valueOf(item.getQuantidade()));
        holder.imgProdutoCarrinho.setImageResource(item.getImagem());
        // Mostra o subtotal da linha (preço x quantidade), não o preço unitário:
        // é o que o cliente confere antes de fechar o pedido.
        holder.txtPrecoCarrinho.setText(item.getSubtotalFormatado());

        holder.btnMais.setOnClickListener(v -> {
            item.setQuantidade(item.getQuantidade() + 1);
            atualizarLinha(holder);
        });

        holder.btnMenos.setOnClickListener(v -> {
            if (item.getQuantidade() > 1) {
                item.setQuantidade(item.getQuantidade() - 1);
                atualizarLinha(holder);
            }
        });

        holder.btnExcluir.setOnClickListener(v -> {
            int posicao = holder.getBindingAdapterPosition();
            if (posicao == RecyclerView.NO_POSITION) {
                return;
            }
            ItemCarrinho removido = listaCarrinho.remove(posicao);
            notifyItemRemoved(posicao);
            // As linhas seguintes mudaram de posição; sem isso os botões
            // continuariam apontando para o item errado.
            notifyItemRangeChanged(posicao, listaCarrinho.size() - posicao);
            if (listener != null) {
                listener.onItemRemovido(removido);
                listener.onCarrinhoAlterado();
            }
        });
    }

    private void atualizarLinha(@NonNull CarrinhoViewHolder holder) {
        int posicao = holder.getBindingAdapterPosition();
        if (posicao != RecyclerView.NO_POSITION) {
            notifyItemChanged(posicao);
        }
        if (listener != null) {
            listener.onCarrinhoAlterado();
        }
    }

    @Override
    public int getItemCount() {
        return listaCarrinho.size();
    }
}
