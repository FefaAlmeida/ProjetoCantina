package com.example.projetocantina;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * Porta de entrada do app.
 *
 * <p>A autenticação é conferida contra {@link ContaLocal}, o cadastro em
 * memória — não há backend nem persistência. A troca por uma chamada de API
 * acontece em {@link #autenticar()}.</p>
 */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail;
    private TextInputLayout tilSenha;
    private TextInputEditText etEmail;
    private TextInputEditText etSenha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tilEmail = findViewById(R.id.tilEmail);
        tilSenha = findViewById(R.id.tilSenha);
        etEmail = findViewById(R.id.etEmail);
        etSenha = findViewById(R.id.etSenha);

        MaterialButton btnEntrar = findViewById(R.id.btnEntrar);
        TextView tvRegister = findViewById(R.id.tvRegister);

        btnEntrar.setOnClickListener(v -> autenticar());

        tvRegister.setOnClickListener(v ->
                startActivity(new Intent(this, CadastroActivity.class)));
    }

    private void autenticar() {
        if (!validar()) {
            return;
        }

        String email = String.valueOf(etEmail.getText());
        String senha = String.valueOf(etSenha.getText());

        ContaLocal contas = ContaLocal.get();
        if (!contas.existe(email)) {
            tilEmail.setError(getString(R.string.login_erro_conta_inexistente));
            etEmail.requestFocus();
            return;
        }
        if (!contas.entrar(email, senha)) {
            tilSenha.setError(getString(R.string.login_erro_senha_incorreta));
            etSenha.requestFocus();
            return;
        }

        Intent intent = new Intent(this, CategoriasActivity.class);
        // Impede que o botão "voltar" da tela inicial devolva para o login.
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private boolean validar() {
        tilEmail.setError(null);
        tilSenha.setError(null);

        CharSequence email = etEmail.getText() == null ? "" : etEmail.getText();
        CharSequence senha = etSenha.getText() == null ? "" : etSenha.getText();

        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError(getString(R.string.login_erro_email));
            etEmail.requestFocus();
            return false;
        }

        if (TextUtils.isEmpty(senha)) {
            tilSenha.setError(getString(R.string.login_erro_senha));
            etSenha.requestFocus();
            return false;
        }

        return true;
    }
}
