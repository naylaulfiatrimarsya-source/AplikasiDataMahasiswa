package com.example.aplikasidatamahasiswa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etUsernameLogin, etPasswordLogin;
    Button btnLogin;
    TextView tvRegister;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsernameLogin = findViewById(R.id.etUsernameLogin);
        etPasswordLogin = findViewById(R.id.etPasswordLogin);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        db = new DatabaseHelper(this);

        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        btnLogin.setOnClickListener(v -> {

            String username = etUsernameLogin.getText().toString();
            String password = etPasswordLogin.getText().toString();

            if(username.isEmpty() || password.isEmpty()){
                Toast.makeText(this,
                        "Username dan Password harus diisi",
                        Toast.LENGTH_SHORT).show();
            }
            else{

                boolean cek = db.checkUser(username, password);

                if(cek){
                    Toast.makeText(this,
                            "Login Berhasil",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity.this,
                            DashboardActivity.class);
                    startActivity(intent);

                }else{
                    Toast.makeText(this,
                            "Username atau Password Salah",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}