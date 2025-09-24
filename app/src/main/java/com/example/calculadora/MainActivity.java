package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fathzer.soft.javaluator.DoubleEvaluator;



public class MainActivity extends AppCompatActivity {
    private TextView tvRes; // mostrar el resultat
    private StringBuilder expressio = new StringBuilder(); // ex: "33+5+15")

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvRes = findViewById(R.id.tvRes);
        Button btn0 = findViewById(R.id.button0);
        Button btn1 = findViewById(R.id.button1);
        Button btn2 = findViewById(R.id.button2);
        Button btn3 = findViewById(R.id.button3);
        Button btn4 = findViewById(R.id.button4);
        Button btn5 = findViewById(R.id.button5);
        Button btn6 = findViewById(R.id.button6);
        Button btn7 = findViewById(R.id.button7);
        Button btn8 = findViewById(R.id.button8);
        Button btn9 = findViewById(R.id.button9);
        Button btnLimpiar = findViewById(R.id.buttonLimpiar);
        Button btnPoint = findViewById(R.id.buttonPoint);
        Button btnPlus = findViewById(R.id.buttonPlus);
        Button btnEquals = findViewById(R.id.buttonEqual);
        Button btnDivide = findViewById(R.id.buttonDivide);
        Button btnMenus = findViewById(R.id.buttonMenus);
        Button btnPer = findViewById(R.id.buttonPer);

        // Listeners
        btn0.setOnClickListener(v -> afegirNum("0"));
        btn1.setOnClickListener(v -> afegirNum("1"));
        btn2.setOnClickListener(v -> afegirNum("2"));
        btn3.setOnClickListener(v -> afegirNum("3"));
        btn4.setOnClickListener(v -> afegirNum("4"));
        btn5.setOnClickListener(v -> afegirNum("5"));
        btn6.setOnClickListener(v -> afegirNum("6"));
        btn7.setOnClickListener(v -> afegirNum("7"));
        btn8.setOnClickListener(v -> afegirNum("8"));
        btn9.setOnClickListener(v -> afegirNum("9"));
        btnPoint.setOnClickListener(v -> afegirNum("."));
        btnLimpiar.setOnClickListener(v -> limpiar());
        btnPlus.setOnClickListener(v -> operacioSuma());
        btnMenus.setOnClickListener(v -> operacioResta());
        btnDivide.setOnClickListener(v -> operacioDivision());
        btnPer.setOnClickListener(v -> operacioMulti());
        btnEquals.setOnClickListener(v -> evaluar());


        actualitzar();
    }

    private void afegirNum(String c) {
        expressio.append(c);
        tvRes.setText(expressio.toString());
        actualitzar();
    }


    private boolean comprovarUltimoCaracter() {
        char lastChar = expressio.charAt(expressio.length()-1);
        if (lastChar == '+' || lastChar == '-' || lastChar == '*' || lastChar == '/') {
            return true;
        }
        return false;
    }
    private void operacioSuma() {
        // Permetre '+' només si encara no n'hi ha (evita "33++-5")
        // codi ...
        if (comprovarUltimoCaracter()) return;
        expressio.append("+");
        tvRes.setText(expressio.toString());
        actualitzar();
    }
    private void operacioResta() {
        // Permetre '+' només si encara no n'hi ha (evita "33++-5")
        // codi ...
        if (comprovarUltimoCaracter()) return;
        expressio.append("-");
        tvRes.setText(expressio.toString());
        actualitzar();
    }
    private void operacioDivision() {
        // Permetre '+' només si encara no n'hi ha (evita "33++-5")
        // codi ...
        if (comprovarUltimoCaracter()) return;
        expressio.append("/");
        tvRes.setText(expressio.toString());
        actualitzar();
    }
    private void operacioMulti() {
        // Permetre '+' només si encara no n'hi ha (evita "33++-5")
        // codi ...
        if (comprovarUltimoCaracter()) return;
        expressio.append("*");
        tvRes.setText(expressio.toString());
        actualitzar();
    }
    private void limpiar() {
        expressio.setLength(0);
        actualitzar();
    }

    private void evaluar() {
        // https://mvnrepository.com/artifact/com.fathzer/javaluator
        // https://github.com/fathzer/javaluator  3.0.6
        // "(2^3-1)*sin(pi/4)/ln(pi^2)" = 2.1619718020347976

        // evaluem
        DoubleEvaluator evaluator = new DoubleEvaluator();
        Double result = evaluator.evaluate(expressio.toString());

        // mostrem resultat
        // try/catch
        tvRes.setText(result.toString());
        expressio.setLength(0);

    }

    private void actualitzar() {
        tvRes.setText(expressio.toString());
    }
}