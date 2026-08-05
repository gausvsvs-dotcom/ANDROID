package com.example.aplikasidaftartugas;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.app.DatePickerDialog;
import java.util.Calendar;

import androidx.appcompat.app.AppCompatActivity;

public class TambahActivity extends AppCompatActivity {

    EditText etJudul, etDeadline;
    Spinner spStatus;
    Button btnSimpan;

    SQLiteHelper sqLiteHelper;

    String[] status = {"Belum", "Selesai"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah);

        etJudul = findViewById(R.id.etJudul);
        etDeadline = findViewById(R.id.etDeadline);
        etDeadline.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            int tahun = calendar.get(Calendar.YEAR);
            int bulan = calendar.get(Calendar.MONTH);
            int hari = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    TambahActivity.this,
                    (view, year, month, dayOfMonth) -> {

                        String tanggal = dayOfMonth + "/" + (month + 1) + "/" + year;
                        etDeadline.setText(tanggal);

                    },
                    tahun,
                    bulan,
                    hari
            );

            datePickerDialog.show();
        });
        spStatus = findViewById(R.id.spStatus);
        btnSimpan = findViewById(R.id.btnSimpan);

        sqLiteHelper = new SQLiteHelper(this);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                status
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String judul = etJudul.getText().toString();
                String deadline = etDeadline.getText().toString();
                String status = spStatus.getSelectedItem().toString();

                if (judul.isEmpty() || deadline.isEmpty()) {
                    Toast.makeText(TambahActivity.this, "Data tidak boleh kosong", Toast.LENGTH_SHORT).show();
                } else {

                    sqLiteHelper.tambahTugas(judul, deadline, status);

                    Toast.makeText(TambahActivity.this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();

                    finish();
                }
            }
        });
    }
}