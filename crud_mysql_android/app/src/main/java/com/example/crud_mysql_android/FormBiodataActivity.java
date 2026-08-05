package com.example.crud_mysql_android;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.crud_mysql_android.data.ApiResponse;
import com.example.crud_mysql_android.data.Biodata;
import com.example.crud_mysql_android.databinding.ActivityFormBiodataBinding;
import com.example.crud_mysql_android.network.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormBiodataActivity extends AppCompatActivity {

    private ActivityFormBiodataBinding binding;
    private Integer editingId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityFormBiodataBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        int id = getIntent().getIntExtra("id", -1);

        if (id != -1) {
            editingId = id;
        }

        String nama = getIntent().getStringExtra("nama");
        String alamat = getIntent().getStringExtra("alamat");

        if (nama != null) {
            binding.etNama.setText(nama);
        }

        if (alamat != null) {
            binding.etAlamat.setText(alamat);
        }

        binding.btnSimpan.setOnClickListener(v -> simpanData());
    }

    private void simpanData() {

        String nama = binding.etNama.getText().toString().trim();
        String alamat = binding.etAlamat.getText().toString().trim();

        if (nama.isEmpty() || alamat.isEmpty()) {
            Toast.makeText(
                    this,
                    "Nama dan alamat wajib diisi",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        Call<ApiResponse> call;

        if (editingId == null) {
            call = RetrofitClient
                    .getApiService()
                    .createBiodata(new Biodata(nama, alamat));
        } else {
            call = RetrofitClient
                    .getApiService()
                    .updateBiodata(
                            new Biodata(editingId, nama, alamat)
                    );
        }

        call.enqueue(new Callback<ApiResponse>() {

            @Override
            public void onResponse(
                    @NonNull Call<ApiResponse> call,
                    @NonNull Response<ApiResponse> response
            ) {

                if (response.isSuccessful()) {

                    Toast.makeText(
                            FormBiodataActivity.this,
                            "Berhasil disimpan",
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                } else {

                    Toast.makeText(
                            FormBiodataActivity.this,
                            "Gagal menyimpan data",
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
                        FormBiodataActivity.this,
                        "Gagal: " + t.getMessage(),
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}