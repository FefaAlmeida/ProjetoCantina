package com.example.projetocantina;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.widget.PopupMenu;

/**
 * Liga o cabeçalho de {@code include_header.xml} a uma tela.
 *
 * <p>Antes cada tela repetia o próprio cabeçalho — com verde, altura e botões
 * ligeiramente diferentes, e nenhum deles clicável. Aqui a montagem acontece
 * num lugar só: seta de voltar, menu e badge do carrinho passam a se comportar
 * igual em todas as telas.</p>
 */
public final class Cabecalho {

    private Cabecalho() {
    }

    /**
     * @param mostrarVoltar {@code true} nas telas internas (mostra a seta),
     *                      {@code false} na tela inicial (mostra o menu).
     */
    public static void montar(Activity activity, boolean mostrarVoltar) {
        ImageButton btnVoltar = activity.findViewById(R.id.btnCabecalhoVoltar);
        ImageButton btnMenu = activity.findViewById(R.id.btnCabecalhoMenu);
        ImageButton btnCarrinho = activity.findViewById(R.id.btnCabecalhoCarrinho);

        if (btnVoltar != null) {
            btnVoltar.setVisibility(mostrarVoltar ? View.VISIBLE : View.GONE);
            btnVoltar.setOnClickListener(v -> activity.finish());
        }

        if (btnMenu != null) {
            btnMenu.setVisibility(mostrarVoltar ? View.GONE : View.VISIBLE);
            btnMenu.setOnClickListener(v -> abrirMenu(activity, v));
        }

        if (btnCarrinho != null) {
            btnCarrinho.setOnClickListener(v -> {
                // Estando já no carrinho, o botão não deve empilhar outra cópia da tela.
                if (!(activity instanceof CarrinhoActivity)) {
                    activity.startActivity(new Intent(activity, CarrinhoActivity.class));
                }
            });
        }

        atualizarBadge(activity);
    }

    /** Reflete no badge a quantidade atual do carrinho; sem itens, ele some. */
    public static void atualizarBadge(Activity activity) {
        TextView badge = activity.findViewById(R.id.txtCabecalhoBadge);
        if (badge == null) {
            return;
        }

        int quantidade = Carrinho.get().getQuantidadeTotal();
        if (quantidade > 0) {
            badge.setText(quantidade > 9 ? "9+" : String.valueOf(quantidade));
            badge.setVisibility(View.VISIBLE);
        } else {
            badge.setVisibility(View.GONE);
        }
    }

    private static void abrirMenu(Activity activity, View ancora) {
        PopupMenu menu = new PopupMenu(activity, ancora);
        menu.getMenuInflater().inflate(R.menu.menu_cabecalho, menu.getMenu());
        menu.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.menu_sair) {
                sair(activity);
                return true;
            }
            return false;
        });
        menu.show();
    }

    private static void sair(Activity activity) {
        ContaLocal.get().sair();
        Carrinho.get().limpar();
        Intent intent = new Intent(activity, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        activity.startActivity(intent);
        activity.finish();
    }
}
