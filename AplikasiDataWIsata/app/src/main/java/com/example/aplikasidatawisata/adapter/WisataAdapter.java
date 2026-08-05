package com.example.aplikasidatawisata.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.aplikasidatawisata.R;
import com.example.aplikasidatawisata.data.Wisata;

import java.util.List;

public class WisataAdapter extends RecyclerView.Adapter<WisataAdapter.ViewHolder> {

    private List<Wisata> listWisata;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Wisata wisata);
    }

    public WisataAdapter(List<Wisata> listWisata,
                         OnItemClickListener listener) {
        this.listWisata = listWisata;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_wisata, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Wisata wisata = listWisata.get(position);

        holder.tvNama.setText(wisata.getNama_tempat());
        holder.tvKota.setText(wisata.getKota());
        holder.tvHarga.setText(
                "Rp " + String.format(
                        java.util.Locale.US,
                        "%,d",
                        wisata.getHarga_tiket()
                ).replace(",", ".")
        );
        holder.tvJam.setText(
                wisata.getJam_operasional()
        );

        holder.itemView.setOnClickListener(v ->
                listener.onItemClick(wisata)
        );
    }

    @Override
    public int getItemCount() {
        return listWisata.size();
    }

    public void updateData(List<Wisata> dataBaru) {
        this.listWisata = dataBaru;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNama, tvKota, tvHarga, tvJam;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama = itemView.findViewById(R.id.tvNama);
            tvKota = itemView.findViewById(R.id.tvKota);
            tvHarga = itemView.findViewById(R.id.tvHarga);
            tvJam = itemView.findViewById(R.id.tvJam);
        }
    }
}