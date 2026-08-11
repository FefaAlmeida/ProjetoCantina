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

    private List<Categoria> listaCategorias;

    public AdapterCategoria(List<Categoria> listaCategorias) {
        this.listaCategorias = listaCategorias;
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

        // Nomes ajustados para bater com o MyViewHolder abaixo:
        holder.titulo.setText(categoria.getTitulo());
        holder.descricao.setText(categoria.getSubtitulo());
        holder.imagem.setImageResource(categoria.getIconeResId());
    }

    @Override
    public int getItemCount() {
        return listaCategorias.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView titulo, descricao;
        ImageView imagem;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            titulo = itemView.findViewById(R.id.txtTituloCategoria);
            descricao = itemView.findViewById(R.id.txtDescricaoCategoria);
            imagem = itemView.findViewById(R.id.imgCategoria);
        }
    }
}