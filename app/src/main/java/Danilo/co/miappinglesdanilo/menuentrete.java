package Danilo.co.miappinglesdanilo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class menuentrete extends AppCompatActivity {
Button btncuentos, btnsolar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_menuentrete);

        Animation siguiente = AnimationUtils.loadAnimation(this, R.anim.animacion3);

        btncuentos=findViewById(R.id.btncuentos);
        btncuentos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent ircuentos = new Intent(menuentrete.this,scroll.class);
                startActivity(ircuentos);
                btncuentos.startAnimation(siguiente);
            }
        });
        btnsolar=findViewById(R.id.btnSolar);
        btnsolar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent irsolar = new Intent(menuentrete.this,scroll2.class);
                startActivity(irsolar);
                btnsolar.startAnimation(siguiente);

            }
        });
    }
}