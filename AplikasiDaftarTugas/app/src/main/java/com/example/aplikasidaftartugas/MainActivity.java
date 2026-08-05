package com.example.aplikasidaftartugas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    SQLiteHelper sqLiteHelper;

    RecyclerView recyclerView;
    Button btnTambah;
    RecyclerViewAdapter adapter;
    SearchView searchView;

    ArrayList<HashMap<String, String>> daftarTugas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sqLiteHelper = new SQLiteHelper(this);

        recyclerView = findViewById(R.id.recyclerView);
        btnTambah = findViewById(R.id.btnTambah);
        searchView = findViewById(R.id.searchView);

        daftarTugas = sqLiteHelper.tampilData();

        adapter = new RecyclerViewAdapter(this, daftarTugas);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {

                daftarTugas.clear();
                daftarTugas.addAll(sqLiteHelper.cariData(newText));
                adapter.notifyDataSetChanged();

                return true;
            }
        });

        btnTambah.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, TambahActivity.class);
            startActivity(intent);

        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        daftarTugas.clear();
        daftarTugas.addAll(sqLiteHelper.tampilData());
        adapter.notifyDataSetChanged();
    }
}