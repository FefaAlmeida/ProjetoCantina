package com.example.projetocantina;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Contas do app, guardadas em memória.
 *
 * <p>É o ponto de encontro entre o cadastro e o login enquanto não há backend:
 * o cadastro grava a conta aqui e o login confere. Nada vai para disco, então
 * as contas criadas somem quando o processo morre — por isso a conta de
 * demonstração ({@link #EMAIL_DEMO}) já nasce cadastrada, senão um app recém
 * aberto não teria nenhuma conta e a tela de login ficaria intransponível.</p>
 *
 * <p>Quando houver persistência, basta trocar o miolo desta classe.</p>
 */
public final class ContaLocal {

    /** Conta que já vem criada, para o app ser navegável sem passar pelo cadastro. */
    public static final String EMAIL_DEMO = "teste@cantina.com";
    public static final String SENHA_DEMO = "123456";

    private static final ContaLocal INSTANCIA = new ContaLocal();

    private final Map<String, Conta> contas = new LinkedHashMap<>();
    private Conta logada;

    private ContaLocal() {
        contas.put(chave(EMAIL_DEMO), new Conta("Visitante", EMAIL_DEMO, "", SENHA_DEMO));
    }

    public static ContaLocal get() {
        return INSTANCIA;
    }

    public boolean existe(String email) {
        return contas.containsKey(chave(email));
    }

    /**
     * Cria a conta e já deixa a sessão aberta para ela.
     *
     * @return false se o e-mail já estiver cadastrado.
     */
    public boolean cadastrar(String nome, String email, String telefone, String senha) {
        if (existe(email)) {
            return false;
        }
        Conta conta = new Conta(nome, email, telefone, senha);
        contas.put(chave(email), conta);
        logada = conta;
        return true;
    }

    /**
     * Abre a sessão se as credenciais baterem.
     *
     * @return false se o e-mail não estiver cadastrado ou a senha não conferir.
     */
    public boolean entrar(String email, String senha) {
        Conta conta = contas.get(chave(email));
        if (conta == null || !conta.getSenha().equals(senha)) {
            return false;
        }
        logada = conta;
        return true;
    }

    public void sair() {
        logada = null;
    }

    public Conta getLogada() {
        return logada;
    }

    /** E-mail é identidade, não texto: espaços e maiúsculas não podem criar contas diferentes. */
    private static String chave(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    /** Uma conta criada no cadastro. */
    public static final class Conta {

        private final String nome;
        private final String email;
        private final String telefone;
        private final String senha;

        Conta(String nome, String email, String telefone, String senha) {
            this.nome = nome;
            this.email = email;
            this.telefone = telefone;
            this.senha = senha;
        }

        public String getNome() {
            return nome;
        }

        public String getEmail() {
            return email;
        }

        public String getTelefone() {
            return telefone;
        }

        String getSenha() {
            return senha;
        }
    }
}
