package com.example.projetocantina;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/**
 * Tela inicial depois do login: a grade de categorias da cantina.
 * Tocar numa categoria abre o cardápio já filtrado por ela.
 */
public class CategoriasActivity extends AppCompatActivity implements AdapterCategoria.OnCategoriaClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categorias);

        Cabecalho.montar(this, false);

        RecyclerView rvCategorias = findViewById(R.id.rvCategorias);
        rvCategorias.setLayoutManager(new GridLayoutManager(this, 3));
        rvCategorias.setAdapter(new AdapterCategoria(Catalogo.getCategorias(), this));
        // A grade não rola sozinha: quem rola é o NestedScrollView que a envolve.
        rvCategorias.setNestedScrollingEnabled(false);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Voltando do cardápio ou do carrinho, o badge precisa refletir o total atual.
        Cabecalho.atualizarBadge(this);
    }

    @Override
    public void onCategoriaClick(Categoria categoria) {
        Intent intent = new Intent(this, CardapioActivity.class);
        intent.putExtra(CardapioActivity.EXTRA_CATEGORIA, categoria.getChave());
        intent.putExtra(CardapioActivity.EXTRA_TITULO, categoria.getTitulo());
        startActivity(intent);
    }
}
