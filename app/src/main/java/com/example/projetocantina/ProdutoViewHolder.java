package com.example.projetocantina;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ProdutoViewHolder extends RecyclerView.ViewHolder {

    ImageView imgProduto;
    TextView txtNome;
    TextView txtDescricao;
    TextView txtPreco;
    ImageButton btnAdicionar;

    public ProdutoViewHolder(@NonNull View itemView) {
        super(itemView);

        imgProduto = itemView.findViewById(R.id.imgProduto);
        txtNome = itemView.findViewById(R.id.txtNome);
        txtDescricao = itemView.findViewById(R.id.txtDescricao);
        txtPreco = itemView.findViewById(R.id.txtPreco);
        btnAdicionar = itemView.findViewById(R.id.btnAdicionar);
    }
}