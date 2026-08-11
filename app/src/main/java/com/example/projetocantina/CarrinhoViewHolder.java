package com.example.projetocantina;

import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class CarrinhoViewHolder extends RecyclerView.ViewHolder {

    ImageView imgProdutoCarrinho;
    TextView txtNomeCarrinho;
    TextView txtDescricaoCarrinho;
    TextView txtPrecoCarrinho;
    TextView txtQuantidade;

    Button btnMenos;
    Button btnMais;

    ImageButton btnExcluir;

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