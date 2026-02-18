package com.example.formnavigationap;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Screen2Activity extends AppCompatActivity {

    TextView tvNom, tvEmail, tvPhone, tvAdresse, tvVille;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen2);

        tvNom = findViewById(R.id.tvNom);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        tvAdresse = findViewById(R.id.tvAdresse);
        tvVille = findViewById(R.id.tvVille);

        String nom = getIntent().getStringExtra("nom");
        String email = getIntent().getStringExtra("email");
        String phone = getIntent().getStringExtra("phone");
        String adresse = getIntent().getStringExtra("adresse");
        String ville = getIntent().getStringExtra("ville");

        tvNom.setText("Nom : " + nom);
        tvEmail.setText("Email : " + email);
        tvPhone.setText("Téléphone : " + phone);
        tvAdresse.setText("Adresse : " + adresse);
        tvVille.setText("Ville : " + ville);
    }
}
