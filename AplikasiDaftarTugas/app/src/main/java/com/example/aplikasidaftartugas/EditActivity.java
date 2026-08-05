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

public class EditActivity extends AppCompatActivity {

    EditText etJudul, etDeadline;
    Spinner spStatus;
    Button btnUpdate;

    SQLiteHelper sqLiteHelper;

    String id;
    String[] status = {"Belum", "Selesai"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        etJudul = findViewById(R.id.etJudul);
        etDeadline = findViewById(R.id.etDeadline);
        etDeadline.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            int tahun = calendar.get(Calendar.YEAR);
            int bulan = calendar.get(Calendar.MONTH);
            int hari = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    EditActivity.this,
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
        btnUpdate = findViewById(R.id.btnUpdate);

        sqLiteHelper = new SQLiteHelper(this);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                status
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapter);

        id = getIntent().getStringExtra("id");
        etJudul.setText(getIntent().getStringExtra("judul"));
        etDeadline.setText(getIntent().getStringExtra("deadline"));


        String sts = getIntent().getStringExtra("status");
        if (sts.equals("Belum")) {
            spStatus.setSelection(0);
        } else {
            spStatus.setSelection(1);
        }

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String judul = etJudul.getText().toString();
                String deadline = etDeadline.getText().toString();
                String status = spStatus.getSelectedItem().toString();

                if (judul.isEmpty() || deadline.isEmpty()) {
                    Toast.makeText(EditActivity.this, "Data tidak boleh kosong", Toast.LENGTH_SHORT).show();
                } else {

                    sqLiteHelper.editData(id, judul, deadline, status);

                    Toast.makeText(EditActivity.this, "Data berhasil diubah", Toast.LENGTH_SHORT).show();

                    finish();
                }
            }
        });
    }
}