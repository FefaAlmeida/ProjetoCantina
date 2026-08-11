package com.example.projetocantina;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoActivity extends AppCompatActivity {

    private RecyclerView recyclerCarrinho;
    private CarrinhoAdapter carrinhoAdapter;
    private List<ItemCarrinho> listaCarrinho;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrinho);

        recyclerCarrinho = findViewById(R.id.recyclerCarrinho);

        recyclerCarrinho.setLayoutManager(
                new LinearLayoutManager(this)
        );

        listaCarrinho = new ArrayList<>();

        listaCarrinho.add(new ItemCarrinho(
                "Pão de Queijo",
                "Pão de queijo quentinho.",
                "R$ 7,00",
                R.drawable.paodequeijo,
                1
        ));

        listaCarrinho.add(new ItemCarrinho(
                "Misto Quente",
                "Pão, presunto e queijo.",
                "R$ 9,00",
                R.drawable.mistoquente,
                1
        ));

        listaCarrinho.add(new ItemCarrinho(
                "Coxinha",
                "Coxinha recheada com frango.",
                "R$ 8,00",
                R.drawable.coxinha,
                1
        ));

        carrinhoAdapter = new CarrinhoAdapter(listaCarrinho);

        recyclerCarrinho.setAdapter(carrinhoAdapter);
    }
}