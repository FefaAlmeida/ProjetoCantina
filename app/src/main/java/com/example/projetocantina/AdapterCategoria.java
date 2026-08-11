package com.example.projetocantina;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterCategoria extends RecyclerView.Adapter<AdapterCategoria.MyViewHolder> {

    /** Avisa a tela inicial de qual categoria foi tocada. */
    public interface OnCategoriaClickListener {
        void onCategoriaClick(Categoria categoria);
    }

    private final List<Categoria> listaCategorias;
    private final OnCategoriaClickListener listener;

    public AdapterCategoria(List<Categoria> listaCategorias, OnCategoriaClickListener listener) {
        this.listaCategorias = listaCategorias;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemLista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_categoria, parent, false);
        return new MyViewHolder(itemLista);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Categoria categoria = listaCategorias.get(position);

        holder.titulo.setText(categoria.getTitulo());
        holder.descricao.setText(categoria.getSubtitulo());
        holder.imagem.setImageResource(categoria.getIcone());
        holder.imagem.setContentDescription(holder.itemView.getContext().getString(categoria.getTitulo()));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCategoriaClick(categoria);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaCategorias.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        final TextView titulo;
        final TextView descricao;
        final ImageView imagem;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            titulo = itemView.findViewById(R.id.txtTituloCategoria);
            descricao = itemView.findViewById(R.id.txtDescricaoCategoria);
            imagem = itemView.findViewById(R.id.imgCategoria);
        }
    }
}
