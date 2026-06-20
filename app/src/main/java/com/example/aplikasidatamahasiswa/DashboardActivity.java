package com.example.aplikasidatamahasiswa;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    Button btnTambahData;
    ListView listView;
    DatabaseHelper db;

    ArrayList<String> listNama = new ArrayList<>();
    ArrayList<String> listNim = new ArrayList<>();
    ArrayList<String> listJurusan = new ArrayList<>();
    ArrayList<Integer> listId = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnTambahData = findViewById(R.id.btnTambahData);
        listView = findViewById(R.id.listView);
        db = new DatabaseHelper(this);

        btnTambahData.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, TambahMahasiswaActivity.class));
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(DashboardActivity.this, DetailActivity.class);
            intent.putExtra("ID", listId.get(position));
            intent.putExtra("NAMA", listNama.get(position));
            intent.putExtra("NIM", listNim.get(position));
            intent.putExtra("JURUSAN", listJurusan.get(position));
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        tampilData();
    }

    private void tampilData() {
        listNama.clear();
        listNim.clear();
        listJurusan.clear();
        listId.clear();

        Cursor cursor = db.getAllMahasiswa();
        try {
            while (cursor.moveToNext()) {
                listId.add(cursor.getInt(0));
                listNim.add(cursor.getString(1));
                listNama.add(cursor.getString(2));
                listJurusan.add(cursor.getString(3));
            }
        } finally {
            cursor.close();
        }

        // Custom adapter untuk tampilan item_mahasiswa
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                R.layout.item_mahasiswa, R.id.tvNama, listNama) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext())
                            .inflate(R.layout.item_mahasiswa, parent, false);
                }
                TextView tvNama = convertView.findViewById(R.id.tvNama);
                TextView tvNim = convertView.findViewById(R.id.tvNim);
                TextView tvJurusan = convertView.findViewById(R.id.tvJurusan);

                tvNama.setText(listNama.get(position));
                tvNim.setText("NIM: " + listNim.get(position));
                tvJurusan.setText(listJurusan.get(position));

                return convertView;
            }
        };

        listView.setAdapter(adapter);
    }
}