package com.example.crud_sqlite;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;

public class TambahBiodataActivity extends AppCompatActivity {

    EditText edtNama, edtAlamat;
    Button btnSimpan;
    SQLiteHelper helper;
    String id = "";
    Toolbar toolbarTambah;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_biodata);
        toolbarTambah = findViewById(R.id.toolbarTambah);
        toolbarTambah.setNavigationOnClickListener(v -> {
            finish();
        });
        edtNama = findViewById(R.id.edtNama);
        edtAlamat = findViewById(R.id.edtAlamat);
        btnSimpan = findViewById(R.id.btnSimpan);

        helper = new SQLiteHelper(this);
        // Cek apakah data yang dikirim untuk edit
        if (getIntent().hasExtra("id")) {

            id = getIntent().getStringExtra("id");
            HashMap<String, String> data =
                    helper.tampilBiodataBerdasarkanId(
                            Integer.parseInt(id)
                    );
            edtNama.setText(data.get("nama"));
            edtAlamat.setText(data.get("alamat"));
            btnSimpan.setText("UPDATE");

        }
        btnSimpan.setOnClickListener(v -> {
            String nama =
                    edtNama.getText()
                            .toString()
                            .trim();
            String alamat =
                    edtAlamat.getText()
                            .toString()
                            .trim();

            if (nama.isEmpty()) {
                edtNama.setError("Nama wajib diisi");
                edtNama.requestFocus();
                return;
            }
            if (alamat.isEmpty()) {
                edtAlamat.setError("Alamat wajib diisi");
                edtAlamat.requestFocus();
                return;
            }

            if (id.isEmpty()) {
                long hasil =
                        helper.tambahBiodata(
                                nama,
                                alamat
                        );
                if (hasil > 0) {
                    Toast.makeText(
                            this,
                            "Data berhasil ditambahkan",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            } else {
                int hasil =
                        helper.updateBiodata(
                                Integer.parseInt(id),
                                nama,
                                alamat
                        );
                if (hasil > 0) {
                    Toast.makeText(
                            this,
                            "Data berhasil diubah",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
            finish();
        });
    }
}