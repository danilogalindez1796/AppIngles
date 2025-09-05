package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Menuapp extends AppCompatActivity {
    Button btnColors,btnFruts,btnAnimals;
    TextView textmenu;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menuapp);

        textmenu =findViewById(R.id.textMenu);
        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);

        btnColors =findViewById(R.id.btnColores);

        btnColors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irColores = new Intent(Menuapp.this,Colores.class);
                startActivity(irColores);
                btnColors.startAnimation(siguiente);
            }
        });


        btnFruts =findViewById(R.id.btnFrutas);

        btnFruts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irFrutas = new Intent(Menuapp.this,Frutas.class);
                startActivity(irFrutas);
                btnFruts.startAnimation(siguiente);
            }
        });


        btnAnimals = findViewById(R.id.btnanimales);

        btnAnimals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irAnimales = new Intent(Menuapp.this,Animales.class);
                startActivity(irAnimales);
                btnAnimals.startAnimation(siguiente);
            }
        });
    }
}