package com.example.projetocantina;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CarrinhoAdapter extends RecyclerView.Adapter<CarrinhoViewHolder> {

    private List<ItemCarrinho> listaCarrinho;

    public CarrinhoAdapter(List<ItemCarrinho> listaCarrinho) {
        this.listaCarrinho = listaCarrinho;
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
        holder.txtPrecoCarrinho.setText(item.getPreco());
        holder.txtQuantidade.setText(String.valueOf(item.getQuantidade()));
        holder.imgProdutoCarrinho.setImageResource(item.getImagem());

        // Botão +
        holder.btnMais.setOnClickListener(v -> {
            int quantidade = item.getQuantidade();
            quantidade++;

            item.setQuantidade(quantidade);

            holder.txtQuantidade.setText(
                    String.valueOf(item.getQuantidade())
            );
        });

        // Botão -
        holder.btnMenos.setOnClickListener(v -> {
            int quantidade = item.getQuantidade();

            if (quantidade > 1) {
                quantidade--;

                item.setQuantidade(quantidade);

                holder.txtQuantidade.setText(
                        String.valueOf(item.getQuantidade())
                );
            }
        });

        // Excluir item
        holder.btnExcluir.setOnClickListener(v -> {

            int posicao = holder.getAdapterPosition();

            if (posicao != RecyclerView.NO_POSITION) {
                listaCarrinho.remove(posicao);
                notifyItemRemoved(posicao);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaCarrinho.size();
    }
}