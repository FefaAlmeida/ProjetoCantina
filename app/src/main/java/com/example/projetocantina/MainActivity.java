package com.example.projetocantina;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvCategorias;
    private AdapterCategoria adapterCategoria;
    private List<Categoria> listaCategorias = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Oculta a Action Bar padrão caso ela exista no seu tema
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        rvCategorias = findViewById(R.id.rvCategorias);

        // Define a grade de 3 colunas para o RecyclerView
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        rvCategorias.setLayoutManager(gridLayoutManager);

        // Carrega os dados das categorias
        carregarCategorias();

        // Inicializa e conecta o Adapter
        adapterCategoria = new AdapterCategoria(listaCategorias);
        rvCategorias.setAdapter(adapterCategoria);
    }

    private void carregarCategorias() {
        // Ícone temporário do sistema
        int iconePadrao = android.R.drawable.ic_menu_gallery;

        listaCategorias.add(new Categoria("Promoções", "Ofertas especiais para você", R.drawable.ic_promocoes));
        listaCategorias.add(new Categoria("Salgados", "Assados, fritos e lanches", R.drawable.ic_salgados));
        listaCategorias.add(new Categoria("Pães", "Fresquinhos e variados", R.drawable.ic_paes));
        listaCategorias.add(new Categoria("Refeições", "Almoço e jantar completos", R.drawable.ic_refeicoes));
        listaCategorias.add(new Categoria("Bebidas Quentes", "Cafés, chás e achocolatados", R.drawable.ic_bebidas_quentes));
        listaCategorias.add(new Categoria("Bebidas Geladas", "Sucos, refrigerantes e água", R.drawable.ic_bebidas_geladas));
        listaCategorias.add(new Categoria("Sobremesas", "Doces para todos os momentos", R.drawable.ic_sobremesas));
        listaCategorias.add(new Categoria("Vegetariano", "Opções sem carne", R.drawable.ic_vegetariano));
    }
}