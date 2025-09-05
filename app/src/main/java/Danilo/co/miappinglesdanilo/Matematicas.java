package Danilo.co.miappinglesdanilo;

import static android.widget.Toast.LENGTH_SHORT;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Matematicas extends AppCompatActivity {
    private StringBuilder historial = new StringBuilder();
    Button btnborrar, btnSuma,btnResta, btnMultiplicacion, btnDivision;
    EditText edtNum1, edtNum2;
    TextView txtResultado, txthistorial;
    double Suma, Resta,Multiplicacion,Division ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_matematicas);


        btnborrar=findViewById(R.id.btnBorrar);
        txthistorial = findViewById(R.id.txthistorial);
        btnborrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edtNum1.setText("");
                edtNum2.setText("");
                txtResultado.setText("\uD835\uDE9B\uD835\uDE8E\uD835\uDE9C\uD835\uDE9E\uD835\uDE95\uD835\uDE9D\uD835\uDE8A\uD835\uDE8D\uD835\uDE98 : ");
                historial.setLength(0);
                txthistorial.setText("Historial de resultados:");

            }
        });
        edtNum1= findViewById(R.id.edtNum1);
        edtNum2 = findViewById(R.id.edtNum2);

        txtResultado = findViewById(R.id.textResultado);

        btnSuma = findViewById(R.id.btnSuma);
        btnSuma.setOnClickListener(new View.OnClickListener() {
            @Override
                    public void onClick(View view) {
                String Num1 = edtNum1.getText().toString();
                String Num2 = edtNum2.getText().toString();
                if (Num1.isEmpty() || Num2.isEmpty()) {
                    Toast.makeText(Matematicas.this, "Por favor, ingresa ambos números", Toast.LENGTH_SHORT).show();
                    return;
                }
                double num1 = Double.parseDouble(Num1);
                double num2 = Double.parseDouble(Num2);
                Suma = num1 + num2;
                txtResultado.setText("\uD835\uDE74\uD835\uDE95 \uD835\uDE9B\uD835\uDE8E\uD835\uDE9C\uD835\uDE9E\uD835\uDE95\uD835\uDE9D\uD835\uDE8A\uD835\uDE8D\uD835\uDE98 \uD835\uDE8E\uD835\uDE9C\n = " + Suma);
                historial.append("Suma: ").append(num1).append(" + ").append(num2).append(" = ").append(Suma).append("\n");
                txthistorial.setText(historial.toString());

                }
            });

btnResta = findViewById(R.id.btnResta);
        btnResta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String Num1 = edtNum1.getText().toString();
                String Num2 = edtNum2.getText().toString();
                if (Num1.isEmpty() || Num2.isEmpty()) {
                    Toast.makeText(Matematicas.this, "Por favor, ingresa ambos números", Toast.LENGTH_SHORT).show();
                    return;
                }
                double num1 = Double.parseDouble(Num1);
                double num2 = Double.parseDouble(Num2);
                Resta = num1 - num2;
                txtResultado.setText("\uD835\uDE74\uD835\uDE95 \uD835\uDE9B\uD835\uDE8E\uD835\uDE9C\uD835\uDE9E\uD835\uDE95\uD835\uDE9D\uD835\uDE8A\uD835\uDE8D\uD835\uDE98 \uD835\uDE8E\uD835\uDE9C\n =  " + Resta);
                historial.append("resta: ").append(num1).append(" - ").append(num2).append(" = ").append(Resta).append("\n");
                txthistorial.setText(historial.toString());
            }
        });

        btnMultiplicacion = findViewById(R.id.btnMultiplicacion);
        btnMultiplicacion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String Num1 = edtNum1.getText().toString();
                String Num2 = edtNum2.getText().toString();
                if (Num1.isEmpty() || Num2.isEmpty()) {
                    Toast.makeText(Matematicas.this, "Por favor, ingresa ambos números", Toast.LENGTH_SHORT).show();
                    return;
                }
                double num1 = Double.parseDouble(Num1);
                double num2 = Double.parseDouble(Num2);
                Multiplicacion = num1 * num2;
                txtResultado.setText("\uD835\uDE74\uD835\uDE95 \uD835\uDE9B\uD835\uDE8E\uD835\uDE9C\uD835\uDE9E\uD835\uDE95\uD835\uDE9D\uD835\uDE8A\uD835\uDE8D\uD835\uDE98 \uD835\uDE8E\uD835\uDE9C\n =  " + Multiplicacion);
                historial.append("Multiplicacion: ").append(num1).append(" * ").append(num2).append(" = ").append(Multiplicacion).append("\n");
                txthistorial.setText(historial.toString()); }
        });

        btnDivision = findViewById(R.id.btnDivision);
        btnDivision.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String Num1 = edtNum1.getText().toString();
                String Num2 = edtNum2.getText().toString();
                if (Num1.isEmpty() || Num2.isEmpty()) {
                    Toast.makeText(Matematicas.this, "Por favor, ingresa ambos números", Toast.LENGTH_SHORT).show();
                    return;
                }
                double num1 = Double.parseDouble(Num1);
                double num2 = Double.parseDouble(Num2);
                btnDivision.setOnClickListener(v -> {
                    if (num2 == 0) {
                        txtResultado.setText("Error: No se puede dividir por cero");
                    } else {
                        Division = num1 /num2;
                        txtResultado.setText("\uD835\uDE74\uD835\uDE95 \uD835\uDE9B\uD835\uDE8E\uD835\uDE9C\uD835\uDE9E\uD835\uDE95\uD835\uDE9D\uD835\uDE8A\uD835\uDE8D\uD835\uDE98 \uD835\uDE8E\uD835\uDE9C\n =   " + Division );
                        historial.append("Division: ").append(num1).append(" / ").append(num2).append(" = ").append(Division).append("\n");
                        txthistorial.setText(historial.toString()); }

                });

            }
        });
    }
}