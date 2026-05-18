package com.example.mydataapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public class DashboardActivity extends AppCompatActivity {

    EditText etNim, etNama, etProdi, etKelas, etAlamat, etEmail;
    Button btnTambah, btnLogout;
    ListView listView;
    TextView tvWelcome;

    ArrayList<String> displayList = new ArrayList<>();
    ArrayAdapter<String> adapter;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        etNim     = findViewById(R.id.etNim);
        etNama    = findViewById(R.id.etNama);
        etProdi   = findViewById(R.id.etProdi);
        etKelas   = findViewById(R.id.etKelas);
        etAlamat  = findViewById(R.id.etAlamat);
        etEmail   = findViewById(R.id.etEmail);
        btnTambah = findViewById(R.id.btnTambah);
        btnLogout = findViewById(R.id.btnLogout);
        listView  = findViewById(R.id.listView);
        tvWelcome = findViewById(R.id.tvWelcome);

        prefs = getSharedPreferences("MyDataApp", MODE_PRIVATE);

        // Ambil username dari Intent, kalau null ambil dari SharedPreferences
        String username = getIntent().getStringExtra("username");
        if (username == null) {
            username = prefs.getString("username", "User");
        }
        tvWelcome.setText("Selamat Datang, " + username + "!");

        // Load data tersimpan dari SharedPreferences
        loadData();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        listView.setAdapter(adapter);

        btnTambah.setOnClickListener(v -> {
            String nim    = etNim.getText().toString().trim();
            String nama   = etNama.getText().toString().trim();
            String prodi  = etProdi.getText().toString().trim();
            String kelas  = etKelas.getText().toString().trim();
            String alamat = etAlamat.getText().toString().trim();
            String email  = etEmail.getText().toString().trim();

            if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty() ||
                    kelas.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Simpan ke SharedPreferences
            saveData(nim, nama, prodi, kelas, alamat, email);

            // Tampilkan di ListView
            String item = "NIM: " + nim + " | " + nama + "\n" +
                    "Prodi: " + prodi + " - Kelas: " + kelas + "\n" +
                    "Alamat: " + alamat + "\n" +
                    "Email: " + email;
            displayList.add(item);
            adapter.notifyDataSetChanged();

            // Kosongkan semua field
            etNim.setText("");
            etNama.setText("");
            etProdi.setText("");
            etKelas.setText("");
            etAlamat.setText("");
            etEmail.setText("");

            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            // Hanya hapus status login, data tetap tersimpan
            prefs.edit().putBoolean("isLoggedIn", false).apply();

            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void saveData(String nim, String nama, String prodi,
                          String kelas, String alamat, String email) {
        try {
            String existing = prefs.getString("dataList", "[]");
            JSONArray jsonArray = new JSONArray(existing);

            JSONObject obj = new JSONObject();
            obj.put("nim", nim);
            obj.put("nama", nama);
            obj.put("prodi", prodi);
            obj.put("kelas", kelas);
            obj.put("alamat", alamat);
            obj.put("email", email);

            jsonArray.put(obj);
            prefs.edit().putString("dataList", jsonArray.toString()).apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadData() {
        try {
            displayList.clear();
            String existing = prefs.getString("dataList", "[]");
            JSONArray jsonArray = new JSONArray(existing);

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                String item = "NIM: " + obj.getString("nim") + " | " + obj.getString("nama") + "\n" +
                        "Prodi: " + obj.getString("prodi") + " - Kelas: " + obj.getString("kelas") + "\n" +
                        "Alamat: " + obj.getString("alamat") + "\n" +
                        "Email: " + obj.getString("email");
                displayList.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}