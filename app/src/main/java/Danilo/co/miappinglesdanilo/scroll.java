package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class scroll extends AppCompatActivity {
Button btnOk;
ImageView imggato, imgprincipito, imgprincipe;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_scroll);
        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);
        imggato=findViewById(R.id.imggatocuento);
        imggato.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irgato = new Intent(scroll.this,gatoconbotas.class);
                startActivity(irgato);
                imggato.startAnimation(siguiente);
            }
        });

        imgprincipito=findViewById(R.id.imgprincipitocuento);
        imgprincipito.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irprincipito = new Intent(scroll.this,elprincipito.class);
                startActivity(irprincipito);
                imgprincipito.startAnimation(siguiente);
            }
        });

        imgprincipe=findViewById(R.id.imgprincipecuento);
        imgprincipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irprincipe = new Intent(scroll.this,elprincipe.class);
                startActivity(irprincipe);
                imgprincipe.startAnimation(siguiente);
            }
        });


        btnOk= findViewById(R.id.btnOK);

        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent Irscroll = new Intent(scroll.this,menuentrete.class);
                startActivity(Irscroll);
            }

        });
    }
}