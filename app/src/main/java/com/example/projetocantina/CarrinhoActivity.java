package com.example.projetocantina;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

/**
 * Revisão do pedido: itens, quantidades e total.
 * Os valores são recalculados a cada +, - ou exclusão.
 */
public class CarrinhoActivity extends AppCompatActivity implements CarrinhoAdapter.OnCarrinhoAlteradoListener {

    private TextView txtSubtotal;
    private TextView txtTotal;
    private TextView txtVazio;
    private View grupoResumo;
    private MaterialButton btnPagamento;
    private CarrinhoAdapter carrinhoAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrinho);

        Cabecalho.montar(this, true);

        txtSubtotal = findViewById(R.id.txtSubtotal);
        txtTotal = findViewById(R.id.txtTotal);
        txtVazio = findViewById(R.id.txtCarrinhoVazio);
        grupoResumo = findViewById(R.id.grupoResumo);
        btnPagamento = findViewById(R.id.btnPagamento);

        RecyclerView recyclerCarrinho = findViewById(R.id.recyclerCarrinho);
        recyclerCarrinho.setLayoutManager(new LinearLayoutManager(this));
        carrinhoAdapter = new CarrinhoAdapter(Carrinho.get().getItens(), this);
        recyclerCarrinho.setAdapter(carrinhoAdapter);

        btnPagamento.setOnClickListener(v -> {
            if (Carrinho.get().estaVazio()) {
                Toast.makeText(this, R.string.carrinho_vazio, Toast.LENGTH_SHORT).show();
                return;
            }
            startActivity(new Intent(this, PagamentoActivity.class));
        });

        atualizarTotais();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // O carrinho pode ter mudado enquanto esta tela estava parada — itens
        // adicionados no cardápio, ou a lista esvaziada ao confirmar o pedido.
        carrinhoAdapter.notifyDataSetChanged();
        atualizarTotais();
    }

    @Override
    public void onCarrinhoAlterado() {
        atualizarTotais();
    }

    @Override
    public void onItemRemovido(ItemCarrinho item) {
        Toast.makeText(this, getString(R.string.carrinho_item_removido, item.getNome()),
                Toast.LENGTH_SHORT).show();
    }

    private void atualizarTotais() {
        String total = Carrinho.get().getTotalFormatado();
        txtSubtotal.setText(getString(R.string.carrinho_subtotal, total));
        txtTotal.setText(getString(R.string.carrinho_total, total));

        boolean vazio = Carrinho.get().estaVazio();
        txtVazio.setVisibility(vazio ? View.VISIBLE : View.GONE);
        grupoResumo.setVisibility(vazio ? View.GONE : View.VISIBLE);
        btnPagamento.setEnabled(!vazio);

        Cabecalho.atualizarBadge(this);
    }
}
