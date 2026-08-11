package com.example.projetocantina;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/**
 * Uma categoria da tela inicial. Guarda os ids dos textos (e não o texto
 * pronto) para que a tradução continue saindo de strings.xml.
 *
 * <p>A {@code chave} é o que liga a categoria aos produtos do
 * {@link Catalogo} quando o cardápio é aberto.</p>
 */
public class Categoria {

    @StringRes
    private final int titulo;
    @StringRes
    private final int subtitulo;
    @DrawableRes
    private final int icone;
    private final String chave;

    public Categoria(@StringRes int titulo, @StringRes int subtitulo, @DrawableRes int icone, String chave) {
        this.titulo = titulo;
        this.subtitulo = subtitulo;
        this.icone = icone;
        this.chave = chave;
    }

    @StringRes
    public int getTitulo() {
        return titulo;
    }

    @StringRes
    public int getSubtitulo() {
        return subtitulo;
    }

    @DrawableRes
    public int getIcone() {
        return icone;
    }

    public String getChave() {
        return chave;
    }
}
