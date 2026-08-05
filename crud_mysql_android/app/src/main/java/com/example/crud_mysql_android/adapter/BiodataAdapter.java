package com.example.crud_mysql_android.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crud_mysql_android.R;
import com.example.crud_mysql_android.data.Biodata;

import java.util.ArrayList;
import java.util.List;

public class BiodataAdapter extends RecyclerView.Adapter<BiodataAdapter.ViewHolder> {

    private List<Biodata> data = new ArrayList<>();

    public interface OnItemActionListener {
        void onEdit(Biodata biodata);
        void onDelete(Biodata biodata);
    }

    private final OnItemActionListener listener;

    public BiodataAdapter(List<Biodata> data, OnItemActionListener listener) {
        this.data = data;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_biodata, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Biodata biodata = data.get(position);

        holder.tvNama.setText(biodata.getNama());
        holder.tvAlamat.setText(biodata.getAlamat());

        holder.itemView.setOnClickListener(v ->
                listener.onEdit(biodata)
        );

        holder.itemView.setOnLongClickListener(v -> {
            listener.onDelete(biodata);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public void updateData(List<Biodata> newData) {
        data.clear();

        if (newData != null) {
            data.addAll(newData);
        }

        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNama;
        TextView tvAlamat;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama = itemView.findViewById(R.id.tvNama);
            tvAlamat = itemView.findViewById(R.id.tvAlamat);
        }
    }
}