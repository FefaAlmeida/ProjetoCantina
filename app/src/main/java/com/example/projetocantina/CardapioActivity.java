package com.example.projetocantina;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CardapioActivity extends AppCompatActivity {

    private RecyclerView recyclerProdutos;
    private ProdutoAdapter produtoAdapter;
    private List<Produto> listaProdutos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cardapio);

        // Encontra o RecyclerView do XML
        recyclerProdutos = findViewById(R.id.recyclerProdutos);

        // Faz os produtos aparecerem um embaixo do outro
        recyclerProdutos.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // Cria a lista
        listaProdutos = new ArrayList<>();

        // Produtos temporários - apenas frontend
        listaProdutos.add(new Produto(
                "Pão de Queijo",
                "Pão de queij0",
                "R$ 7,00",
                R.drawable.paodequeijo
        ));

        listaProdutos.add(new Produto(
                "Frango Especial",
                "Pão, frango desfiado, catupiry, alface e cenoura ralada.",
                "R$ 22,90",
                R.drawable.ic_launcher_foreground
        ));

        listaProdutos.add(new Produto(
                "Bacon Cheddar",
                "Pão, hambúrguer, bacon crocante, cheddar e molho barbecue.",
                "R$ 26,90",
                R.drawable.ic_launcher_foreground
        ));

        listaProdutos.add(new Produto(
                "Veggie Burger",
                "Pão integral, hambúrguer vegetal, alface, tomate e maionese vegana.",
                "R$ 23,90",
                R.drawable.ic_launcher_foreground
        ));

        listaProdutos.add(new Produto(
                "Batata com Cheddar e Bacon",
                "Batata frita crocante com cheddar cremoso e bacon.",
                "R$ 18,90",
                R.drawable.ic_launcher_foreground
        ));

        // Conecta a lista ao Adapter
        produtoAdapter = new ProdutoAdapter(listaProdutos);

        // Coloca o Adapter no RecyclerView
        recyclerProdutos.setAdapter(produtoAdapter);
    }
}