package com.example.konversisuhu;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etSuhu;
    Spinner spAsal, spTujuan;
    Button btnKonversi;
    TextView tvHasil;

    String[] satuan = {"Celcius", "Fahrenheit", "Kelvin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etSuhu = findViewById(R.id.etSuhu);
        spAsal = findViewById(R.id.spAsal);
        spTujuan = findViewById(R.id.spTujuan);
        btnKonversi = findViewById(R.id.btnKonversi);
        tvHasil = findViewById(R.id.tvHasil);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.spinner_item,
                satuan
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spAsal.setAdapter(adapter);
        spTujuan.setAdapter(adapter);

        btnKonversi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (etSuhu.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Masukkan suhu!", Toast.LENGTH_SHORT).show();
                    return;
                }

                double suhu = Double.parseDouble(etSuhu.getText().toString());
                String asal = spAsal.getSelectedItem().toString();
                String tujuan = spTujuan.getSelectedItem().toString();

                double hasil = konversiSuhu(suhu, asal, tujuan);

                tvHasil.setText("Hasil: " + hasil);
            }
        });
    }

    private double konversiSuhu(double suhu, String asal, String tujuan) {

        // Konversi ke Celcius dulu
        double celcius = suhu;

        if (asal.equals("Fahrenheit")) {
            celcius = (suhu - 32) * 5 / 9;
        } else if (asal.equals("Kelvin")) {
            celcius = suhu - 273;
        }

        // Dari Celcius ke tujuan
        if (tujuan.equals("Fahrenheit")) {
            return (celcius * 9 / 5) + 32;
        } else if (tujuan.equals("Kelvin")) {
            return celcius + 273;
        } else {
            return celcius;
        }
    }
}