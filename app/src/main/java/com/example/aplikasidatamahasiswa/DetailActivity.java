package com.example.aplikasidatamahasiswa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    TextView tvNama, tvNim, tvJurusan, tvNamaHeader, tvNimHeader;
    Button btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvNama = findViewById(R.id.tvNama);
        tvNim = findViewById(R.id.tvNim);
        tvJurusan = findViewById(R.id.tvJurusan);
        tvNamaHeader = findViewById(R.id.tvNamaHeader);
        tvNimHeader = findViewById(R.id.tvNimHeader);
        btnKembali = findViewById(R.id.btnKembali);

        // Ambil data dari Intent
        String nama = getIntent().getStringExtra("NAMA");
        String nim = getIntent().getStringExtra("NIM");
        String jurusan = getIntent().getStringExtra("JURUSAN");

        // Tampilkan ke View
        tvNama.setText(nama);
        tvNim.setText(nim);
        tvJurusan.setText(jurusan);
        tvNamaHeader.setText(nama);
        tvNimHeader.setText("NIM: " + nim);

        btnKembali.setOnClickListener(v -> finish());
    }
}