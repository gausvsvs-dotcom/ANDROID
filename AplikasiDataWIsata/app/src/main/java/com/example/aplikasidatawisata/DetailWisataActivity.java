package com.example.aplikasidatawisata;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.aplikasidatawisata.network.ApiService;
import com.example.aplikasidatawisata.network.RetrofitClient;
import com.example.aplikasidatawisata.data.ApiResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import androidx.appcompat.app.AlertDialog;

public class DetailWisataActivity extends AppCompatActivity {

    TextView tvDetailNama, tvDetailKota, tvDetailHarga,
            tvDetailJam, tvDetailDeskripsi;

    Button btnEdit, btnHapus, btnBack;

    ApiService apiService;

    int idWisata;
    String namaTempat, kota, jamOperasional, deskripsi;
    int hargaTiket;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_wisata);

        btnBack = findViewById(R.id.btnBack);
        tvDetailNama = findViewById(R.id.tvDetailNama);
        tvDetailKota = findViewById(R.id.tvDetailKota);
        tvDetailHarga = findViewById(R.id.tvDetailHarga);
        tvDetailJam = findViewById(R.id.tvDetailJam);
        tvDetailDeskripsi = findViewById(R.id.tvDetailDeskripsi);

        btnEdit = findViewById(R.id.btnEdit);
        btnHapus = findViewById(R.id.btnHapus);

        apiService = RetrofitClient.getApiService();

        // Mengambil data dari Intent
        idWisata = getIntent().getIntExtra("id", -1);
        namaTempat = getIntent().getStringExtra("nama_tempat");
        kota = getIntent().getStringExtra("kota");
        hargaTiket = getIntent().getIntExtra("harga_tiket", 0);
        jamOperasional = getIntent().getStringExtra("jam_operasional");
        deskripsi = getIntent().getStringExtra("deskripsi");

        // Menampilkan data
        tvDetailNama.setText(namaTempat);
        tvDetailKota.setText("Kota: " + kota);
        tvDetailHarga.setText(
                "Harga Tiket: Rp " + String.format("%,d", hargaTiket)
                        .replace(",", ".")
        );
        tvDetailJam.setText("Jam Operasional: " + jamOperasional);
        tvDetailDeskripsi.setText(deskripsi);
        //Tombol kembali
        btnBack.setOnClickListener(v -> finish());
        // Tombol Edit
        btnEdit.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DetailWisataActivity.this,
                    FormWisataActivity.class
            );

            intent.putExtra("id", idWisata);
            intent.putExtra("nama_tempat", namaTempat);
            intent.putExtra("kota", kota);
            intent.putExtra("harga_tiket", hargaTiket);
            intent.putExtra("jam_operasional", jamOperasional);
            intent.putExtra("deskripsi", deskripsi);

            startActivity(intent);
        });

        // Tombol Hapus
        btnHapus.setOnClickListener(v -> {

            new AlertDialog.Builder(DetailWisataActivity.this)
                    .setTitle("Hapus Wisata")
                    .setMessage(
                            "Apakah anda yakin ingin menghapus data wisata \""
                                    + namaTempat
                                    + "\"?"
                    )
                    .setNegativeButton("Batal", null)
                    .setPositiveButton("Hapus", (dialog, which) -> {
                        hapusWisata();
                    })
                    .show();
        });
    }

    private void hapusWisata() {

        apiService.hapusWisata(idWisata)
                .enqueue(new Callback<ApiResponse>() {

                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            Toast.makeText(
                                    DetailWisataActivity.this,
                                    "Data berhasil dihapus",
                                    Toast.LENGTH_SHORT
                            ).show();

                            finish();

                        } else {

                            Toast.makeText(
                                    DetailWisataActivity.this,
                                    "Gagal menghapus data",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<ApiResponse> call,
                            Throwable t) {

                        Toast.makeText(
                                DetailWisataActivity.this,
                                "Error: " + t.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}