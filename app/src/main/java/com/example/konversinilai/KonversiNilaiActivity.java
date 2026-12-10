package com.example.konversinilai;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class KonversiNilaiActivity extends AppCompatActivity {

    EditText ed_tugas, ed_kehadiran, ed_uts, ed_uas, ed_nilai_angka, ed_huruf;
    Button bt_hitung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_konversi_nilai);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ed_tugas = findViewById(R.id.ed_tugas);
        ed_kehadiran = findViewById(R.id.ed_kehadiran);
        ed_uts = findViewById(R.id.ed_uts);
        ed_uas = findViewById(R.id.ed_uas);
        ed_nilai_angka = findViewById(R.id.ed_nilai_angka);
        ed_huruf = findViewById(R.id.ed_huruf);
        bt_hitung = findViewById(R.id.bt_hitung);

        bt_hitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                float tugas = Float.parseFloat(ed_tugas.getText().toString());
                float kehadiran = Float.parseFloat(ed_kehadiran.getText().toString());

                double nilai_angka = (0.4 * tugas) + (0.6 * kehadiran);

                String p_huruf;
                if (nilai_angka >= 80) {
                    p_huruf = "A";
                } else if (nilai_angka >= 70) {
                    p_huruf = "B";
                } else {
                    p_huruf = "C";
                }

                ed_nilai_angka.setText(String.valueOf(nilai_angka));
                ed_huruf.setText(p_huruf);
            }
        });
    }
}