package com.example.aplikasidaftartugas;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import android.app.AlertDialog;
import android.content.Intent;
public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder> {

    Context context;
    ArrayList<HashMap<String, String>> daftarTugas;

    public RecyclerViewAdapter(Context context, ArrayList<HashMap<String, String>> daftarTugas) {
        this.context = context;
        this.daftarTugas = daftarTugas;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        HashMap<String, String> data = daftarTugas.get(position);

        holder.tvJudul.setText(data.get("judul_tugas"));
        holder.tvDeadline.setText(data.get("deadline"));
        holder.tvStatus.setText(data.get("status"));

        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(context, EditActivity.class);

                intent.putExtra("id", data.get("id_tugas"));
                intent.putExtra("judul", data.get("judul_tugas"));
                intent.putExtra("deadline", data.get("deadline"));
                intent.putExtra("status", data.get("status"));

                context.startActivity(intent);

            }
        });

        holder.btnHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                new AlertDialog.Builder(context)
                        .setTitle("Hapus Data")
                        .setMessage("Yakin ingin menghapus tugas ini?")
                        .setPositiveButton("Ya", (dialog, which) -> {

                            SQLiteHelper helper = new SQLiteHelper(context);

                            helper.hapusData(data.get("id_tugas"));

                            daftarTugas.remove(position);

                            notifyItemRemoved(position);

                        })
                        .setNegativeButton("Batal", null)
                        .show();

            }
        });

    }

    @Override
    public int getItemCount() {
        return daftarTugas.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvJudul, tvDeadline, tvStatus;
        ImageButton btnEdit, btnHapus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvJudul = itemView.findViewById(R.id.tvJudul);
            tvDeadline = itemView.findViewById(R.id.tvDeadline);
            tvStatus = itemView.findViewById(R.id.tvStatus);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnHapus = itemView.findViewById(R.id.btnHapus);
        }
    }
}