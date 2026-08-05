package com.example.aplikasidatawisata;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.aplikasidatawisata.data.ApiResponse;
import com.example.aplikasidatawisata.network.ApiService;
import com.example.aplikasidatawisata.network.RetrofitClient;

import java.util.Calendar;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormWisataActivity extends AppCompatActivity {

    TextView tvJudulForm;

    EditText etNamaTempat,
            etKota,
            etHargaTiket,
            etJamBuka,
            etJamTutup,
            etDeskripsi;

    Button btnSimpan, btnBack;

    ApiService apiService;

    int idWisata = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_wisata);

        // =========================
        // INISIALISASI
        // =========================

        btnBack = findViewById(R.id.btnBack);
        btnSimpan = findViewById(R.id.btnSimpan);

        tvJudulForm = findViewById(R.id.tvJudulForm);

        etNamaTempat = findViewById(R.id.etNamaTempat);
        etKota = findViewById(R.id.etKota);
        etHargaTiket = findViewById(R.id.etHargaTiket);
        etJamBuka = findViewById(R.id.etJamBuka);
        etJamTutup = findViewById(R.id.etJamTutup);
        etDeskripsi = findViewById(R.id.etDeskripsi);

        apiService = RetrofitClient.getApiService();

        // =========================
        // TOMBOL BACK
        // =========================

        btnBack.setOnClickListener(v -> finish());

        // =========================
        // FORMAT HARGA OTOMATIS
        // =========================

        etHargaTiket.addTextChangedListener(new TextWatcher() {

            private boolean sedangFormat = false;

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
            }

            @Override
            public void afterTextChanged(Editable s) {

                if (sedangFormat) {
                    return;
                }

                sedangFormat = true;

                String angka = s.toString()
                        .replace(".", "");

                if (!angka.isEmpty()) {

                    try {

                        long nilai = Long.parseLong(angka);

                        String hasil = String.format(
                                Locale.US,
                                "%,d",
                                nilai
                        ).replace(",", ".");

                        etHargaTiket.setText(hasil);
                        etHargaTiket.setSelection(hasil.length());

                    } catch (NumberFormatException e) {
                        // Abaikan jika input tidak valid
                    }
                }

                sedangFormat = false;
            }
        });

        // =========================
        // TIME PICKER
        // =========================

        etJamBuka.setOnClickListener(
                v -> pilihJam(etJamBuka)
        );

        etJamTutup.setOnClickListener(
                v -> pilihJam(etJamTutup)
        );

        // =========================
        // CEK MODE EDIT
        // =========================

        if (getIntent().hasExtra("id")) {

            idWisata = getIntent().getIntExtra("id", -1);

            tvJudulForm.setText("Edit Wisata");

            etNamaTempat.setText(
                    getIntent().getStringExtra("nama_tempat")
            );

            etKota.setText(
                    getIntent().getStringExtra("kota")
            );

            etHargaTiket.setText(
                    String.valueOf(
                            getIntent().getIntExtra("harga_tiket", 0)
                    )
            );

            // =========================
            // AMBIL JAM DARI DATABASE
            // =========================

            String jamOperasional =
                    getIntent().getStringExtra("jam_operasional");

            if (jamOperasional != null
                    && jamOperasional.contains(" - ")) {

                String[] jam =
                        jamOperasional.split(" - ");

                if (jam.length == 2) {

                    etJamBuka.setText(jam[0]);
                    etJamTutup.setText(jam[1]);
                }
            }

            etDeskripsi.setText(
                    getIntent().getStringExtra("deskripsi")
            );
        }

        // =========================
        // TOMBOL SIMPAN
        // =========================

        btnSimpan.setOnClickListener(
                v -> simpanData()
        );
    }

    // =========================
    // TIME PICKER
    // =========================

    private void pilihJam(EditText target) {

        Calendar calendar = Calendar.getInstance();

        int jam = calendar.get(Calendar.HOUR_OF_DAY);
        int menit = calendar.get(Calendar.MINUTE);

        TimePickerDialog dialog =
                new TimePickerDialog(
                        this,
                        (view, hourOfDay, minute) -> {

                            String waktu = String.format(
                                    Locale.getDefault(),
                                    "%02d:%02d",
                                    hourOfDay,
                                    minute
                            );

                            target.setText(waktu);
                        },
                        jam,
                        menit,
                        true
                );

        dialog.show();
    }

    // =========================
    // SIMPAN DATA
    // =========================

    private void simpanData() {

        String namaTempat =
                etNamaTempat.getText()
                        .toString()
                        .trim();

        String kota =
                etKota.getText()
                        .toString()
                        .trim();

        String hargaText =
                etHargaTiket.getText()
                        .toString()
                        .replace(".", "")
                        .trim();

        String jamBuka =
                etJamBuka.getText()
                        .toString()
                        .trim();

        String jamTutup =
                etJamTutup.getText()
                        .toString()
                        .trim();

        String deskripsi =
                etDeskripsi.getText()
                        .toString()
                        .trim();

        // =========================
        // VALIDASI
        // =========================

        if (namaTempat.isEmpty()
                || kota.isEmpty()
                || hargaText.isEmpty()
                || jamBuka.isEmpty()
                || jamTutup.isEmpty()
                || deskripsi.isEmpty()) {

            Toast.makeText(
                    this,
                    "Semua data harus diisi",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // Gabungkan jam
        String jamOperasional =
                jamBuka + " - " + jamTutup;

        int hargaTiket;

        try {

            hargaTiket =
                    Integer.parseInt(hargaText);

        } catch (NumberFormatException e) {

            Toast.makeText(
                    this,
                    "Harga tiket harus berupa angka",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // =========================
        // TAMBAH / EDIT
        // =========================

        if (idWisata == -1) {

            tambahWisata(
                    namaTempat,
                    kota,
                    hargaTiket,
                    jamOperasional,
                    deskripsi
            );

        } else {

            updateWisata(
                    namaTempat,
                    kota,
                    hargaTiket,
                    jamOperasional,
                    deskripsi
            );
        }
    }

    // =========================
    // TAMBAH WISATA
    // =========================

    private void tambahWisata(
            String namaTempat,
            String kota,
            int hargaTiket,
            String jamOperasional,
            String deskripsi) {

        apiService.tambahWisata(
                namaTempat,
                kota,
                hargaTiket,
                jamOperasional,
                deskripsi
        ).enqueue(new Callback<ApiResponse>() {

            @Override
            public void onResponse(
                    Call<ApiResponse> call,
                    Response<ApiResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().isSuccess()) {

                    Toast.makeText(
                            FormWisataActivity.this,
                            "Data berhasil ditambahkan",
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                } else {

                    Toast.makeText(
                            FormWisataActivity.this,
                            "Gagal menambahkan data",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(
                    Call<ApiResponse> call,
                    Throwable t) {

                Toast.makeText(
                        FormWisataActivity.this,
                        "Error: " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    // =========================
    // UPDATE WISATA
    // =========================

    private void updateWisata(
            String namaTempat,
            String kota,
            int hargaTiket,
            String jamOperasional,
            String deskripsi) {

        apiService.updateWisata(
                idWisata,
                namaTempat,
                kota,
                hargaTiket,
                jamOperasional,
                deskripsi
        ).enqueue(new Callback<ApiResponse>() {

            @Override
            public void onResponse(
                    Call<ApiResponse> call,
                    Response<ApiResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().isSuccess()) {

                    Toast.makeText(
                            FormWisataActivity.this,
                            "Data berhasil diubah",
                            Toast.LENGTH_SHORT
                    ).show();

                    // Kirim data yang BARU langsung ke Detail
                    Intent intent = new Intent(
                            FormWisataActivity.this,
                            DetailWisataActivity.class
                    );

                    intent.putExtra("id", idWisata);
                    intent.putExtra("nama_tempat", namaTempat);
                    intent.putExtra("kota", kota);
                    intent.putExtra("harga_tiket", hargaTiket);
                    intent.putExtra("jam_operasional", jamOperasional);
                    intent.putExtra("deskripsi", deskripsi);

                    startActivity(intent);
                    finish();

                } else {

                    Toast.makeText(
                            FormWisataActivity.this,
                            "Gagal mengubah data",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(
                    Call<ApiResponse> call,
                    Throwable t) {

                Toast.makeText(
                        FormWisataActivity.this,
                        "Error: " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}