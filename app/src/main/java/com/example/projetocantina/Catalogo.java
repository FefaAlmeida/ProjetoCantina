package com.example.projetocantina;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Fonte única das categorias e dos produtos da cantina.
 *
 * <p>Antes cada tela declarava a própria lista no {@code onCreate}, o que fazia
 * o mesmo produto ter preço diferente dependendo de onde era aberto. Centralizar
 * aqui resolve isso e deixa claro qual é o ponto a trocar quando os dados
 * vierem de uma API.</p>
 */
public final class Catalogo {

    public static final String PROMOCOES = "promocoes";
    public static final String SALGADOS = "salgados";
    public static final String PAES = "paes";
    public static final String REFEICOES = "refeicoes";
    public static final String BEBIDAS_QUENTES = "bebidas_quentes";
    public static final String BEBIDAS_GELADAS = "bebidas_geladas";
    public static final String SOBREMESAS = "sobremesas";
    public static final String VEGETARIANO = "vegetariano";

    private Catalogo() {
    }

    public static List<Categoria> getCategorias() {
        return Arrays.asList(
                new Categoria(R.string.categoria_promocoes, R.string.categoria_promocoes_desc,
                        R.drawable.ic_promocoes, PROMOCOES),
                new Categoria(R.string.categoria_salgados, R.string.categoria_salgados_desc,
                        R.drawable.ic_salgados, SALGADOS),
                new Categoria(R.string.categoria_paes, R.string.categoria_paes_desc,
                        R.drawable.ic_paes, PAES),
                new Categoria(R.string.categoria_refeicoes, R.string.categoria_refeicoes_desc,
                        R.drawable.ic_refeicoes, REFEICOES),
                new Categoria(R.string.categoria_bebidas_quentes, R.string.categoria_bebidas_quentes_desc,
                        R.drawable.ic_bebidas_quentes, BEBIDAS_QUENTES),
                new Categoria(R.string.categoria_bebidas_geladas, R.string.categoria_bebidas_geladas_desc,
                        R.drawable.ic_bebidas_geladas, BEBIDAS_GELADAS),
                new Categoria(R.string.categoria_sobremesas, R.string.categoria_sobremesas_desc,
                        R.drawable.ic_sobremesas, SOBREMESAS),
                new Categoria(R.string.categoria_vegetariano, R.string.categoria_vegetariano_desc,
                        R.drawable.ic_vegetariano, VEGETARIANO));
    }

    private static final List<Produto> PRODUTOS = Arrays.asList(
            // Salgados
            new Produto(1, "Coxinha", "Coxinha crocante recheada com frango desfiado.",
                    8.00, R.drawable.coxinha, SALGADOS),
            new Produto(2, "Pão de Queijo", "Assado na hora, quentinho e macio.",
                    7.00, R.drawable.paodequeijo, SALGADOS),
            new Produto(3, "Misto Quente", "Pão de forma, presunto e queijo na chapa.",
                    9.00, R.drawable.mistoquente, SALGADOS),
            new Produto(4, "Empada de Palmito", "Massa amanteigada com recheio cremoso de palmito.",
                    8.50, R.drawable.ic_salgados, SALGADOS),

            // Pães
            new Produto(5, "Pão na Chapa", "Pão francês na chapa com manteiga.",
                    5.50, R.drawable.ic_paes, PAES),
            new Produto(6, "Pão Doce", "Pão doce recheado com creme de baunilha.",
                    6.50, R.drawable.ic_paes, PAES),

            // Refeições
            new Produto(7, "Hambúrguer Gourmet Especial",
                    "Hambúrguer artesanal com queijo, cebola caramelizada e molho especial.",
                    26.90, R.drawable.ic_hamburguer, REFEICOES),
            new Produto(8, "Prato do Dia", "Arroz, feijão, guarnição e proteína do dia.",
                    22.90, R.drawable.ic_refeicoes, REFEICOES),

            // Bebidas quentes
            new Produto(9, "Café Expresso", "Café curto e encorpado.",
                    4.50, R.drawable.ic_bebidas_quentes, BEBIDAS_QUENTES),
            new Produto(10, "Cappuccino", "Café, leite vaporizado e canela.",
                    7.50, R.drawable.ic_bebidas_quentes, BEBIDAS_QUENTES),

            // Bebidas geladas
            new Produto(11, "Suco Natural", "Laranja, limão ou maracujá, feito na hora.",
                    8.00, R.drawable.ic_bebidas_geladas, BEBIDAS_GELADAS),
            new Produto(12, "Refrigerante Lata", "Lata gelada de 350 ml.",
                    6.00, R.drawable.ic_bebidas_geladas, BEBIDAS_GELADAS),

            // Sobremesas
            new Produto(13, "Pudim de Leite", "Fatia generosa com calda de caramelo.",
                    9.50, R.drawable.ic_sobremesas, SOBREMESAS),
            new Produto(14, "Brownie", "Brownie de chocolate meio amargo com nozes.",
                    10.00, R.drawable.ic_sobremesas, SOBREMESAS),

            // Vegetariano
            new Produto(15, "Sanduíche Natural", "Pão integral, ricota temperada, alface e cenoura.",
                    14.90, R.drawable.ic_vegetariano, VEGETARIANO),
            new Produto(16, "Salada de Frutas", "Frutas da estação picadas na hora.",
                    11.00, R.drawable.ic_vegetariano, VEGETARIANO),

            // Promoções
            new Produto(17, "Combo Lanche + Suco", "Misto quente acompanhado de suco natural.",
                    15.00, R.drawable.ic_promocoes, PROMOCOES),
            new Produto(18, "Combo Café da Manhã", "Pão de queijo, café expresso e uma fruta.",
                    12.00, R.drawable.ic_promocoes, PROMOCOES));

    /** Todos os produtos, usado quando o cardápio é aberto sem categoria. */
    public static List<Produto> getProdutos() {
        return new ArrayList<>(PRODUTOS);
    }

    /** Produtos de uma categoria; sem categoria informada, devolve o cardápio inteiro. */
    public static List<Produto> getProdutosPorCategoria(String chave) {
        if (chave == null || chave.isEmpty()) {
            return getProdutos();
        }
        List<Produto> filtrados = new ArrayList<>();
        for (Produto produto : PRODUTOS) {
            if (produto.getCategoria().equals(chave)) {
                filtrados.add(produto);
            }
        }
        return filtrados;
    }
}
