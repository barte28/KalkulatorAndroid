package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;


public class MainActivity extends AppCompatActivity {
    private EditText liczbaEditText;
    private RadioButton radioButtonSumaCyfr;
    private RadioButton radioButtonSilnia;
    private RadioButton radioButtonIleDzielnikow;
    private Button button;
    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        liczbaEditText = findViewById(R.id.editText);
        radioButtonSumaCyfr = findViewById(R.id.radioButton2);
        radioButtonSilnia = findViewById(R.id.radioButton3);
        radioButtonIleDzielnikow = findViewById(R.id.radioButton4);
        button = findViewById(R.id.button);
        textView = findViewById(R.id.textView);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int liczba = Integer.parseInt(liczbaEditText.getText().toString());

                if(radioButtonSumaCyfr.isChecked() == true){
                    textView.setText("Wynik: " + SumaCyfr(liczba));
                }
                else if(radioButtonSilnia.isChecked() == true){
                    textView.setText("Wynik: " + Silnia(liczba));
                }
                else if(radioButtonIleDzielnikow.isChecked() == true){
                    textView.setText("Wynik: " + IleDzielników(liczba));
                }
            }
        });
    }

    private int SumaCyfr(int liczba){
        int suma = 0;
        while(liczba > 0){
            int cyfra = liczba % 10;
            liczba = liczba / 10;
            suma = suma + cyfra;
        }

        return suma;
    }

    private int Silnia(int liczba){
        int wynik = 1;
        for (int i = 1; i <= liczba; i++) {
            wynik = wynik * i;
        }

        return wynik;
    }

    private int IleDzielników(int liczba){
        int wynik = 0;
        for (int i = 1; i <= liczba; i++) {
            if(liczba % i == 0){
                wynik = wynik + 1;
            }
        }
        return wynik;
    }
}