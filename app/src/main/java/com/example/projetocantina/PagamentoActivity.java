package com.example.projetocantina;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

/**
 * Escolha da forma de pagamento e fechamento do pedido.
 *
 * <p>Não há cobrança real: confirmar apenas gera a senha de retirada e leva à
 * tela de confirmação. É aqui que entraria a integração com o meio de
 * pagamento.</p>
 */
public class PagamentoActivity extends AppCompatActivity {

    private View opcaoSelecionada;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pagamento);

        Cabecalho.montar(this, true);

        preencherResumo();

        View opcaoPix = findViewById(R.id.opcaoPix);
        View opcaoCartao = findViewById(R.id.opcaoCartao);
        View opcaoVoucher = findViewById(R.id.opcaoVoucher);

        View.OnClickListener selecionar = this::selecionar;
        opcaoPix.setOnClickListener(selecionar);
        opcaoCartao.setOnClickListener(selecionar);
        opcaoVoucher.setOnClickListener(selecionar);

        // Pix já vem marcado por ser o meio de aprovação imediata.
        selecionar(opcaoPix);

        MaterialButton btnConfirmar = findViewById(R.id.btnConfirmarPagamento);
        btnConfirmar.setOnClickListener(v -> confirmar());
    }

    /**
     * O destaque do topo e o resumo do pedido saem do mesmo carrinho, para que
     * o valor conferido aqui seja exatamente o que foi somado no carrinho.
     */
    private void preencherResumo() {
        Carrinho carrinho = Carrinho.get();
        String total = carrinho.getTotalFormatado();

        ((TextView) findViewById(R.id.txtTotalPagamento)).setText(total);
        ((TextView) findViewById(R.id.txtResumoItens))
                .setText(String.valueOf(carrinho.getQuantidadeTotal()));
        ((TextView) findViewById(R.id.txtResumoSubtotal)).setText(total);
        ((TextView) findViewById(R.id.txtResumoTotal)).setText(total);
    }

    private void selecionar(View opcao) {
        if (opcaoSelecionada != null) {
            opcaoSelecionada.setSelected(false);
        }
        opcaoSelecionada = opcao;
        opcao.setSelected(true);
    }

    private void confirmar() {
        if (opcaoSelecionada == null) {
            Toast.makeText(this, R.string.pagamento_escolha_forma, Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, ConfirmacaoActivity.class);
        // Limpa a pilha: depois de pagar não faz sentido voltar ao carrinho já cobrado.
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
