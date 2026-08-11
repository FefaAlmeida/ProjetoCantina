package com.example.projetocantina;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProdutoAdapter extends RecyclerView.Adapter<ProdutoViewHolder> {

    private List<Produto> listaProdutos;

    // Construtor
    public ProdutoAdapter(List<Produto> listaProdutos) {
        this.listaProdutos = listaProdutos;
    }

    // Cria o card do produto
    @NonNull
    @Override
    public ProdutoViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_produto, parent, false);

        return new ProdutoViewHolder(view);
    }

    // Coloca as informações do produto no card
    @Override
    public void onBindViewHolder(
            @NonNull ProdutoViewHolder holder,
            int position) {

        Produto produto = listaProdutos.get(position);

        holder.txtNome.setText(produto.getNome());
        holder.txtDescricao.setText(produto.getDescricao());
        holder.txtPreco.setText(produto.getPreco());
        holder.imgProduto.setImageResource(produto.getImagem());
    }

    // Quantidade de produtos
    @Override
    public int getItemCount() {
        return listaProdutos.size();
    }

    // Atualiza o RecyclerView com os produtos pesquisados
    public void filtrarLista(List<Produto> listaFiltrada) {
        listaProdutos = listaFiltrada;
        notifyDataSetChanged();
    }
}