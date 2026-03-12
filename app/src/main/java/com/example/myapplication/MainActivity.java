package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toast.makeText(getApplicationContext(), "Função 'onCreate' executada", Toast.LENGTH_SHORT).show();

        EditText editNome = findViewById(R.id.editNome);
        EditText editIdade = findViewById(R.id.editIdade);
        Button btMostrar = findViewById(R.id.btMostrar);

        btMostrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                String nome = editNome.getText().toString();
                int idade = Integer.parseInt(editIdade.getText().toString());
                Toast.makeText(getApplicationContext(), nome + " tem " + idade + " anos.", Toast.LENGTH_SHORT).show();
            }
        });

        Button btTela2 = findViewById(R.id.btTela2);

        btTela2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // REDIRECIONAMENTO PARA A TELA 2 COM O BOTÃO "btTela2"
                String nome = editNome.getText().toString();
                int idade = Integer.parseInt(editIdade.getText().toString());

                Intent it = new Intent(getApplicationContext(), Tela2Activity.class);
                it.putExtra("Nome", nome);
                it.putExtra("Idade", idade);
                startActivity(it);
            }
        });

        Button btCalculadora = findViewById(R.id.btCalculadora);

        btCalculadora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // REDIRECIONAMENTO PARA A TELA DA CALCULADORA
                Intent it2 = new Intent(getApplicationContext(), CalculadoraActivity.class);
                startActivity(it2);
            }
        });
    }
}