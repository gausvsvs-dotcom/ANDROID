package com.example.crud_sqlite;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;


public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerViewBiodata;
    Button buttonTambahBiodata;
    SQLiteHelper sqLiteHelper;
    ArrayList<HashMap<String, String>> listBiodata;
    BiodataAdapter biodataAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerViewBiodata =
                findViewById(R.id.recyclerViewBiodata);
        buttonTambahBiodata =
                findViewById(R.id.buttonTambahBiodata);
        sqLiteHelper = new SQLiteHelper(this);
        recyclerViewBiodata.setLayoutManager(
                new LinearLayoutManager(this)
        );

        buttonTambahBiodata.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    TambahBiodataActivity.class
            );
            startActivity(intent);

        });
        tampilkanData();

    }

    @Override
    protected void onResume() {
        super.onResume();

        // Refresh data setelah tambah/edit/hapus
        tampilkanData();
    }

    private void tampilkanData() {
        listBiodata =
                sqLiteHelper.tampilSemuaBiodata();

        biodataAdapter =
                new BiodataAdapter(
                        this,
                        listBiodata
                );
        recyclerViewBiodata.setAdapter(
                biodataAdapter
        );
    }
}