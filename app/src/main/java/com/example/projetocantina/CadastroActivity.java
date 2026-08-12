package com.example.projetocantina;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * Criação de conta. Como ainda não há backend, a conta é gravada em
 * {@link ContaLocal} — só na memória — e o usuário já entra no app, sem
 * precisar repetir as credenciais no login.
 */
public class CadastroActivity extends AppCompatActivity {

    private static final int TAMANHO_MINIMO_SENHA = 6;

    private TextInputLayout tilNome;
    private TextInputLayout tilEmail;
    private TextInputLayout tilTelefone;
    private TextInputLayout tilSenha;
    private TextInputLayout tilConfirmarSenha;

    private TextInputEditText etNome;
    private TextInputEditText etEmail;
    private TextInputEditText etTelefone;
    private TextInputEditText etSenha;
    private TextInputEditText etConfirmarSenha;

    private CheckBox cbTerms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        tilNome = findViewById(R.id.tilNome);
        tilEmail = findViewById(R.id.tilEmail);
        tilTelefone = findViewById(R.id.tilTelefone);
        tilSenha = findViewById(R.id.tilSenha);
        tilConfirmarSenha = findViewById(R.id.tilConfirmarSenha);

        etNome = findViewById(R.id.etNome);
        etEmail = findViewById(R.id.etEmail);
        etTelefone = findViewById(R.id.etTelefone);
        etSenha = findViewById(R.id.etSenha);
        etConfirmarSenha = findViewById(R.id.etConfirmarSenha);

        cbTerms = findViewById(R.id.cbTerms);

        MaterialButton btnCadastrar = findViewById(R.id.btnCadastrar);
        TextView tvLogin = findViewById(R.id.tvLogin);

        btnCadastrar.setOnClickListener(v -> cadastrar());

        // Ambos voltam para o login, que é a tela que abriu esta.
        tvLogin.setOnClickListener(v -> finish());
        findViewById(R.id.btnVoltarCadastro).setOnClickListener(v -> finish());
    }

    private void cadastrar() {
        if (!validar()) {
            return;
        }

        String nome = texto(etNome);
        boolean criada = ContaLocal.get()
                .cadastrar(nome, texto(etEmail), texto(etTelefone), texto(etSenha));
        if (!criada) {
            erro(tilEmail, R.string.cadastro_erro_email_em_uso);
            return;
        }

        Toast.makeText(this, getString(R.string.cadastro_sucesso, nome), Toast.LENGTH_LONG).show();

        // O cadastro já abriu a sessão: entra direto, sem passar de novo pelo login.
        Intent intent = new Intent(this, CategoriasActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private boolean validar() {
        tilNome.setError(null);
        tilEmail.setError(null);
        tilTelefone.setError(null);
        tilSenha.setError(null);
        tilConfirmarSenha.setError(null);

        String nome = texto(etNome);
        String email = texto(etEmail);
        String telefone = texto(etTelefone);
        String senha = texto(etSenha);
        String confirmacao = texto(etConfirmarSenha);

        if (nome.isEmpty()) {
            return erro(tilNome, R.string.cadastro_erro_nome);
        }
        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return erro(tilEmail, R.string.cadastro_erro_email);
        }
        if (telefone.isEmpty()) {
            return erro(tilTelefone, R.string.cadastro_erro_telefone);
        }
        if (senha.length() < TAMANHO_MINIMO_SENHA) {
            return erro(tilSenha, R.string.cadastro_erro_senha_curta);
        }
        if (!senha.equals(confirmacao)) {
            return erro(tilConfirmarSenha, R.string.cadastro_erro_senha_diferente);
        }
        if (!cbTerms.isChecked()) {
            Toast.makeText(this, R.string.cadastro_erro_termos, Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private boolean erro(TextInputLayout campo, int mensagem) {
        campo.setError(getString(mensagem));
        campo.requestFocus();
        return false;
    }

    private String texto(TextInputEditText campo) {
        return campo.getText() == null ? "" : campo.getText().toString().trim();
    }
}
