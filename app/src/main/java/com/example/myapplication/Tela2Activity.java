package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Tela2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela2);

        Intent it = getIntent();
        String nome = it.getStringExtra("Nome");
        int idade = it.getIntExtra("Idade", 0);

        TextView dadosEnviados = findViewById(R.id.dadosEnviados);
        String texto = "Na tela 2, " + nome + " também tem " + idade + " anos.";
        dadosEnviados.setText(texto);
    }
}