package com.example.projetocantina;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Formatação de valores em real. Fica isolado aqui para que todas as telas
 * mostrem o preço exatamente do mesmo jeito.
 */
public final class Moeda {

    private static final Locale BRASIL = new Locale("pt", "BR");

    private Moeda() {
    }

    /** Ex.: 7.0 -> "R$ 7,00" */
    public static String formatar(double valor) {
        return NumberFormat.getCurrencyInstance(BRASIL).format(valor);
    }
}
