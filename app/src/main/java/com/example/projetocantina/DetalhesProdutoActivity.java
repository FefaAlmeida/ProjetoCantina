package com.example.projetocantina;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.ArrayList;
import java.util.List;

/**
 * Detalhe de um produto, com os adicionais opcionais.
 * O preço mostrado no botão acompanha os adicionais marcados.
 */
public class DetalhesProdutoActivity extends AppCompatActivity {

    public static final String EXTRA_PRODUTO = "produto";

    private static final double PRECO_BACON = 5.00;
    private static final double PRECO_OVO = 3.00;
    private static final double PRECO_CEBOLA = 0.00;

    private Produto produto;
    private CheckBox checkBacon;
    private CheckBox checkOvo;
    private CheckBox checkCebola;
    private TextView txtPrecoProduto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhe);

        Cabecalho.montar(this, true);

        produto = (Produto) getIntent().getSerializableExtra(EXTRA_PRODUTO);
        if (produto == null) {
            // Sem produto não há o que detalhar — evita uma tela vazia e sem saída.
            finish();
            return;
        }

        TextView txtNome = findViewById(R.id.txtNomeProduto);
        TextView txtDescricao = findViewById(R.id.txtDescricaoProduto);
        ShapeableImageView imgProduto = findViewById(R.id.imgProdutoDetalhe);
        txtPrecoProduto = findViewById(R.id.txtPrecoProduto);

        txtNome.setText(produto.getNome());
        txtDescricao.setText(produto.getDescricao());
        imgProduto.setImageResource(produto.getImagem());
        imgProduto.setContentDescription(produto.getNome());

        checkBacon = findViewById(R.id.checkBacon);
        checkOvo = findViewById(R.id.checkOvo);
        checkCebola = findViewById(R.id.checkCebola);

        checkBacon.setOnCheckedChangeListener((b, c) -> atualizarPreco());
        checkOvo.setOnCheckedChangeListener((b, c) -> atualizarPreco());
        checkCebola.setOnCheckedChangeListener((b, c) -> atualizarPreco());

        MaterialButton btnAdicionar = findViewById(R.id.btnAdicionarCarrinho);
        btnAdicionar.setOnClickListener(v -> adicionarAoCarrinho());

        atualizarPreco();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Cabecalho.atualizarBadge(this);
    }

    private double getPrecoAdicionais() {
        double extra = 0d;
        if (checkBacon.isChecked()) {
            extra += PRECO_BACON;
        }
        if (checkOvo.isChecked()) {
            extra += PRECO_OVO;
        }
        if (checkCebola.isChecked()) {
            extra += PRECO_CEBOLA;
        }
        return extra;
    }

    /** Junta os adicionais numa frase só, que vira a descrição da linha do carrinho. */
    private String getDescricaoAdicionais() {
        List<String> escolhidos = new ArrayList<>();
        if (checkBacon.isChecked()) {
            escolhidos.add(getString(R.string.detalhe_bacon_curto));
        }
        if (checkOvo.isChecked()) {
            escolhidos.add(getString(R.string.detalhe_ovo_curto));
        }
        if (checkCebola.isChecked()) {
            escolhidos.add(getString(R.string.detalhe_cebola_curto));
        }
        return TextUtils.join(", ", escolhidos);
    }

    private void atualizarPreco() {
        txtPrecoProduto.setText(Moeda.formatar(produto.getPreco() + getPrecoAdicionais()));
    }

    private void adicionarAoCarrinho() {
        Carrinho.get().adicionar(new ItemCarrinho(
                produto, 1, getDescricaoAdicionais(), getPrecoAdicionais()));
        Cabecalho.atualizarBadge(this);
        Toast.makeText(this, getString(R.string.cardapio_adicionado, produto.getNome()),
                Toast.LENGTH_SHORT).show();
        finish();
    }
}
