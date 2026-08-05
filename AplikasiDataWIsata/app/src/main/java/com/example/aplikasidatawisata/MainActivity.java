package com.example.aplikasidatawisata;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.aplikasidatawisata.adapter.WisataAdapter;
import com.example.aplikasidatawisata.data.ApiResponse;
import com.example.aplikasidatawisata.data.Wisata;
import com.example.aplikasidatawisata.network.ApiService;
import com.example.aplikasidatawisata.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText etSearch;
    Button btnTambah;
    RecyclerView recyclerView;

    WisataAdapter adapter;
    ApiService apiService;

    List<Wisata> listWisata = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etSearch = findViewById(R.id.etSearch);
        btnTambah = findViewById(R.id.btnTambah);
        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new WisataAdapter(
                listWisata,
                wisata -> bukaDetail(wisata)
        );

        recyclerView.setAdapter(adapter);

        apiService = RetrofitClient.getApiService();

        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    FormWisataActivity.class
            );

            startActivity(intent);
        });

        etSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s,
                    int start,
                    int count,
                    int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s,
                    int start,
                    int before,
                    int count) {

                String keyword = s.toString().trim();

                if (keyword.isEmpty()) {
                    loadWisata();
                } else {
                    searchWisata(keyword);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        loadWisata();
    }

    private void loadWisata() {

        apiService.getWisata()
                .enqueue(new Callback<ApiResponse>() {

                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            listWisata.clear();

                            if (response.body().getData() != null) {
                                listWisata.addAll(
                                        response.body().getData()
                                );
                            }

                            adapter.updateData(listWisata);

                        } else {
                            Toast.makeText(
                                    MainActivity.this,
                                    "Gagal mengambil data wisata",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<ApiResponse> call,
                            Throwable t) {

                        Toast.makeText(
                                MainActivity.this,
                                "Error: " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }

    private void searchWisata(String keyword) {

        apiService.searchWisata(keyword)
                .enqueue(new Callback<ApiResponse>() {

                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            listWisata.clear();

                            if (response.body().getData() != null) {
                                listWisata.addAll(
                                        response.body().getData()
                                );
                            }

                            adapter.updateData(listWisata);

                        } else {
                            Toast.makeText(
                                    MainActivity.this,
                                    "Data wisata tidak ditemukan",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<ApiResponse> call,
                            Throwable t) {

                        Toast.makeText(
                                MainActivity.this,
                                "Error: " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }

    private void bukaDetail(Wisata wisata) {

        Intent intent = new Intent(
                MainActivity.this,
                DetailWisataActivity.class
        );

        intent.putExtra("id", wisata.getId());
        intent.putExtra(
                "nama_tempat",
                wisata.getNama_tempat()
        );
        intent.putExtra(
                "kota",
                wisata.getKota()
        );
        intent.putExtra(
                "harga_tiket",
                wisata.getHarga_tiket()
        );
        intent.putExtra(
                "jam_operasional",
                wisata.getJam_operasional()
        );
        intent.putExtra(
                "deskripsi",
                wisata.getDeskripsi()
        );

        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();

        loadWisata();
    }
}