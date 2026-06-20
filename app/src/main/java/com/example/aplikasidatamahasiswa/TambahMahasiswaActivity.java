package com.example.aplikasidatamahasiswa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TambahMahasiswaActivity extends AppCompatActivity {

    EditText etNim, etNama, etJurusan;
    Button btnSimpan;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_mahasiswa);

        etNim = findViewById(R.id.etNim);
        etNama = findViewById(R.id.etNama);
        etJurusan = findViewById(R.id.etJurusan);
        btnSimpan = findViewById(R.id.btnSimpan);

        db = new DatabaseHelper(this);

        btnSimpan.setOnClickListener(v -> {

            String nim = etNim.getText().toString();
            String nama = etNama.getText().toString();
            String jurusan = etJurusan.getText().toString();

            if (nim.isEmpty() || nama.isEmpty() || jurusan.isEmpty()) {
                Toast.makeText(this, "Semua data harus diisi", Toast.LENGTH_SHORT).show();
            } else {

                boolean hasil = db.insertMahasiswa(nim, nama, jurusan);

                if (hasil) {
                    Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Data gagal disimpan", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}