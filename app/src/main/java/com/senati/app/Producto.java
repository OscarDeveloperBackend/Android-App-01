package com.senati.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class Producto extends AppCompatActivity implements View.OnClickListener {
    private Button btnRegresar,btnProcesar;
    private EditText edt01,edt02,edt03;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_producto);

        btnRegresar  = (Button)findViewById(R.id.btnRegresar);
        btnRegresar.setOnClickListener(v->{
            Toast.makeText(this,"Regresando....",Toast.LENGTH_SHORT).show();
            finish();
        });

        btnProcesar = findViewById(R.id.btnProcesar);
        edt01 = findViewById(R.id.edt01);
        edt02 = findViewById(R.id.edt02);
        edt03 = findViewById(R.id.edt03);


        btnProcesar.setOnClickListener(this);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public void onClick(View v) {
        int n1 = Integer.parseInt((edt01.getText()).toString());
        int n2 = Integer.parseInt((edt02.getText()).toString());
        int xsuma = (n1+n2);
        edt03.setText(String.valueOf(xsuma));
    }
}