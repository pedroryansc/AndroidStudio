package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toast.makeText(getApplicationContext(), "Função 'onCreate' executada", Toast.LENGTH_SHORT).show();

        EditText editNome = findViewById(R.id.editText);
        Button btMostrar = findViewById(R.id.btMostrar);

        btMostrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                String nome = editNome.getText().toString();
                Toast.makeText(getApplicationContext(), nome, Toast.LENGTH_SHORT).show();
            }
        });
    }
}