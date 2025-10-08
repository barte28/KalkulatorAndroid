package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {
    private EditText editTextliczba1;
    private EditText editTextliczba2;
    private Button button;
    private Spinner spinner;
    private TextView textViewwynik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        editTextliczba1 = findViewById(R.id.editTextLiczba1);
        editTextliczba2 = findViewById(R.id.editTextLiczba2);
        button = findViewById(R.id.button2);
        spinner = findViewById(R.id.spinner);
        textViewwynik = findViewById(R.id.textView4);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int liczba1 = Integer.parseInt(editTextliczba1.getText().toString());
                int liczba2 = Integer.parseInt(editTextliczba2.getText().toString());
                if(spinner.equals("NWD")){
                    textViewwynik.setText("Wynik: " + NWD(liczba1,liczba2));
                }
                else if(spinner.equals("NWW")){
                    textViewwynik.setText("Wynik: " + NWW(liczba1,liczba2));
                }
                else if(spinner.equals("Potęgowanie")){
                    textViewwynik.setText("Wynik: " + potegowanie(liczba1,liczba2));
                }

            }
        });
    }

    private int NWD(int a, int b){
        while (b != 0){
            int x = b;
            b = a % b;
            a = x;
        }
        return a;
    }

    private int NWW(int a, int b){
        return (a / NWD(a,b) * b);
    }

    private double potegowanie(double podstawa, int wykladnik){
        double wynik = 1;
        boolean czyUjemna = false;

        if (wykladnik < 0){
            czyUjemna = true;
            wykladnik = -wykladnik;
        }
        for (int i = 0; i < wykladnik; i++) {
            wynik = wynik * podstawa;
        }
        if (czyUjemna == true){
            return (1 / wynik);
        }
        return wynik;
    }
}