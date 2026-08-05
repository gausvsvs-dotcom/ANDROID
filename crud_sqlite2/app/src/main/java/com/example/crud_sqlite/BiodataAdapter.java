package com.example.crud_sqlite;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
public class BiodataAdapter extends RecyclerView.Adapter<BiodataAdapter.ViewHolder> {

    private Context context;
    private ArrayList<HashMap<String, String>> list;
    public BiodataAdapter(Context context,
                          ArrayList<HashMap<String, String>> list) {
        this.context = context;
        this.list = list;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                         int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(
                        R.layout.item_biodata,
                        parent,
                        false
                );
        return new ViewHolder(view);

    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,
                                 int position) {
        HashMap<String, String> data =
                list.get(position);
        holder.txtId.setText(data.get("id_biodata"));
        holder.txtNama.setText(data.get("nama"));
        holder.txtAlamat.setText(data.get("alamat"));

        // Tombol Edit
        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(
                    context,
                    TambahBiodataActivity.class
            );
            intent.putExtra(
                    "id",
                    data.get("id_biodata")
            );
            context.startActivity(intent);

        });
        // Tombol Hapus

        holder.btnHapus.setOnClickListener(v -> {
            SQLiteHelper helper =
                    new SQLiteHelper(context);
            int hasil = helper.hapusBiodata(
                    Integer.parseInt(
                            data.get("id_biodata")
                    )
            );
            if (hasil > 0) {
                list.remove(position);
                notifyItemRemoved(position);
                Toast.makeText(
                        context,
                        "Data berhasil dihapus",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
    @Override
    public int getItemCount() {
        return list.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtId;
        TextView txtNama;
        TextView txtAlamat;
        ImageButton btnEdit;
        ImageButton btnHapus;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtId =
                    itemView.findViewById(R.id.txtId);
            txtNama =
                    itemView.findViewById(R.id.txtNama);
            txtAlamat =
                    itemView.findViewById(R.id.txtAlamat);
            btnEdit =
                    itemView.findViewById(R.id.btnEdit);
            btnHapus =
                    itemView.findViewById(R.id.btnHapus);
        }
    }
}