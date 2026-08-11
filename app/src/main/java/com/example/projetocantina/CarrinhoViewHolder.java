package com.example.projetocantina;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class CarrinhoViewHolder extends RecyclerView.ViewHolder {

    final ImageView imgProdutoCarrinho;
    final TextView txtNomeCarrinho;
    final TextView txtDescricaoCarrinho;
    final TextView txtPrecoCarrinho;
    final TextView txtQuantidade;
    final ImageButton btnMenos;
    final ImageButton btnMais;
    final ImageButton btnExcluir;

    public CarrinhoViewHolder(@NonNull View itemView) {
        super(itemView);

        imgProdutoCarrinho = itemView.findViewById(R.id.imgProdutoCarrinho);
        txtNomeCarrinho = itemView.findViewById(R.id.txtNomeCarrinho);
        txtDescricaoCarrinho = itemView.findViewById(R.id.txtDescricaoCarrinho);
        txtPrecoCarrinho = itemView.findViewById(R.id.txtPrecoCarrinho);
        txtQuantidade = itemView.findViewById(R.id.txtQuantidade);
        btnMenos = itemView.findViewById(R.id.btnMenos);
        btnMais = itemView.findViewById(R.id.btnMais);
        btnExcluir = itemView.findViewById(R.id.btnExcluir);
    }
}
