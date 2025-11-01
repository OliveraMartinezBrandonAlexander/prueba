package com.example.examen;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener{

    String numeroImagen[]= {"uno","dos","tres"};
    String tituloImagen[]= {"Deportes 1","Deportes 2","Deportes 3"};
    int imagenes[] ={R.drawable.abrazo,R.drawable.chemms,R.drawable.gatoarmado};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ListView listita = findViewById(R.id.listita);
        listita.setOnItemClickListener(this);

        Adaptador adaptadorcito = new Adaptador(this,numeroImagen,tituloImagen,imagenes);
        listita.setAdapter(adaptadorcito);
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        if(position == 0){
            Intent intentito = new Intent(this, MenuPuntitos.class);
            startActivity(intentito);
        } else if (position == 1){
            Toast.makeText(this, "Hola kikin", Toast.LENGTH_SHORT).show();
        }
        else if (position == 2){
            Toast.makeText(this, "Hola otra vez kikin", Toast.LENGTH_SHORT).show();
        }
    }
}