package com.example.crud_mysql_android;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.crud_mysql_android.adapter.BiodataAdapter;
import com.example.crud_mysql_android.data.ApiResponse;
import com.example.crud_mysql_android.data.Biodata;
import com.example.crud_mysql_android.databinding.ActivityMainBinding;
import com.example.crud_mysql_android.network.RetrofitClient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private BiodataAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new BiodataAdapter(
                new ArrayList<>(),
                new BiodataAdapter.OnItemActionListener() {

                    @Override
                    public void onEdit(Biodata biodata) {
                        openForm(biodata);
                    }

                    @Override
                    public void onDelete(Biodata biodata) {
                        confirmDelete(biodata);
                    }
                }
        );

        binding.recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        binding.recyclerView.setAdapter(adapter);

        binding.fabTambah.setOnClickListener(
                v -> openForm(null)
        );

        binding.swipeRefresh.setOnRefreshListener(
                this::loadData
        );

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        binding.swipeRefresh.setRefreshing(true);

        RetrofitClient
                .getApiService()
                .getAllBiodata()
                .enqueue(new Callback<List<Biodata>>() {

                    @Override
                    public void onResponse(
                            @NonNull Call<List<Biodata>> call,
                            @NonNull Response<List<Biodata>> response
                    ) {

                        binding.swipeRefresh.setRefreshing(false);

                        if (response.isSuccessful()
                                && response.body() != null) {

                            adapter.updateData(response.body());

                        } else {

                            Toast.makeText(
                                    MainActivity.this,
                                    "Gagal memuat data",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            @NonNull Call<List<Biodata>> call,
                            @NonNull Throwable t
                    ) {

                        binding.swipeRefresh.setRefreshing(false);

                        Toast.makeText(
                                MainActivity.this,
                                "Gagal memuat data: "
                                        + t.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

    private void confirmDelete(Biodata biodata) {

        new AlertDialog.Builder(this)
                .setTitle("Hapus Data")
                .setMessage(
                        "Yakin ingin menghapus "
                                + biodata.getNama()
                                + "?"
                )
                .setPositiveButton(
                        "Hapus",
                        (dialog, which) -> deleteData(biodata)
                )
                .setNegativeButton("Batal", null)
                .show();
    }

    private void deleteData(Biodata biodata) {

        Map<String, Integer> body = new HashMap<>();

        body.put(
                "id",
                biodata.getId() != null
                        ? biodata.getId()
                        : 0
        );

        RetrofitClient
                .getApiService()
                .deleteBiodata(body)
                .enqueue(new Callback<ApiResponse>() {

                    @Override
                    public void onResponse(
                            @NonNull Call<ApiResponse> call,
                            @NonNull Response<ApiResponse> response
                    ) {

                        if (response.isSuccessful()) {

                            Toast.makeText(
                                    MainActivity.this,
                                    "Data dihapus",
                                    Toast.LENGTH_SHORT
                            ).show();

                            loadData();

                        } else {

                            Toast.makeText(
                                    MainActivity.this,
                                    "Gagal menghapus data",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            @NonNull Call<ApiResponse> call,
                            @NonNull Throwable t
                    ) {

                        Toast.makeText(
                                MainActivity.this,
                                "Gagal hapus: "
                                        + t.getMessage(),
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

    private void openForm(@Nullable Biodata biodata) {

        Intent intent = new Intent(
                this,
                FormBiodataActivity.class
        );

        if (biodata != null) {

            intent.putExtra("id", biodata.getId());
            intent.putExtra("nama", biodata.getNama());
            intent.putExtra("alamat", biodata.getAlamat());
        }

        startActivity(intent);
    }
}