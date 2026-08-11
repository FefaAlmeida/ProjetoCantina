package com.example.projetocantina;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Lista de produtos de uma categoria, com busca por nome ou descrição.
 * Sem categoria no intent, mostra o cardápio inteiro.
 */
public class CardapioActivity extends AppCompatActivity implements ProdutoAdapter.OnProdutoClickListener {

    public static final String EXTRA_CATEGORIA = "categoria";
    public static final String EXTRA_TITULO = "titulo";

    private ProdutoAdapter produtoAdapter;
    private TextView txtVazio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cardapio);

        Cabecalho.montar(this, true);

        String categoria = getIntent().getStringExtra(EXTRA_CATEGORIA);
        @StringRes int titulo = getIntent().getIntExtra(EXTRA_TITULO, R.string.categorias_titulo);

        TextView txtTitulo = findViewById(R.id.txtTituloCardapio);
        txtTitulo.setText(titulo);

        txtVazio = findViewById(R.id.txtCardapioVazio);

        List<Produto> produtos = Catalogo.getProdutosPorCategoria(categoria);

        RecyclerView recyclerProdutos = findViewById(R.id.recyclerProdutos);
        recyclerProdutos.setLayoutManager(new LinearLayoutManager(this));
        produtoAdapter = new ProdutoAdapter(produtos, this);
        recyclerProdutos.setAdapter(produtoAdapter);

        configurarBusca();
        atualizarEstadoVazio();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Cabecalho.atualizarBadge(this);
    }

    /** Filtra a lista a cada tecla, sem precisar apertar a lupa. */
    private void configurarBusca() {
        EditText edtPesquisa = findViewById(R.id.edtPesquisa);
        edtPesquisa.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                produtoAdapter.filtrar(s.toString());
                atualizarEstadoVazio();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void atualizarEstadoVazio() {
        txtVazio.setVisibility(produtoAdapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onProdutoClick(Produto produto) {
        Intent intent = new Intent(this, DetalhesProdutoActivity.class);
        intent.putExtra(DetalhesProdutoActivity.EXTRA_PRODUTO, produto);
        startActivity(intent);
    }

    @Override
    public void onAdicionarClick(Produto produto) {
        Carrinho.get().adicionar(produto);
        Cabecalho.atualizarBadge(this);
        Toast.makeText(this, getString(R.string.cardapio_adicionado, produto.getNome()),
                Toast.LENGTH_SHORT).show();
    }
}
