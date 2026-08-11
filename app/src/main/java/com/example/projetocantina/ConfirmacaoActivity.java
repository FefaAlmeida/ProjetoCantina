package com.example.projetocantina;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.Locale;
import java.util.Random;

/**
 * Fecha o fluxo: mostra a senha de retirada e esvazia o carrinho.
 */
public class ConfirmacaoActivity extends AppCompatActivity {

    private static final int SENHA_MINIMA = 100;
    private static final int SENHA_MAXIMA = 999;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmacao);

        Cabecalho.montar(this, false);

        // O pedido já foi fechado; segurar os itens faria o próximo pedido
        // começar com o carrinho sujo.
        Carrinho.get().limpar();
        Cabecalho.atualizarBadge(this);

        TextView textSenha = findViewById(R.id.textSenha);
        textSenha.setText(gerarSenha());

        MaterialButton btnNovoPedido = findViewById(R.id.btnNovoPedido);
        btnNovoPedido.setOnClickListener(v -> {
            Intent intent = new Intent(this, CategoriasActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    /**
     * Senha de retirada. Enquanto não há backend emitindo o número do pedido,
     * ela é sorteada localmente na mesma faixa de 3 dígitos usada no balcão.
     */
    private String gerarSenha() {
        int senha = new Random().nextInt(SENHA_MAXIMA - SENHA_MINIMA + 1) + SENHA_MINIMA;
        return String.format(Locale.getDefault(), "%d", senha);
    }
}
