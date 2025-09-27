package com.example.keretaticketapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class TiketAdapter extends RecyclerView.Adapter<TiketAdapter.TiketViewHolder> {

    private List<Tiket> tiketList;
    private List<Tiket> tiketListFull; // untuk filter

    public TiketAdapter(List<Tiket> tiketList) {
        this.tiketList = tiketList;
        this.tiketListFull = new ArrayList<>(tiketList); // simpan semua data
    }

    @NonNull
    @Override
    public TiketViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new TiketViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull TiketViewHolder holder, int position) {
        Tiket tiket = tiketList.get(position);
        holder.tvLine1.setText(tiket.getNama() + " - " + tiket.getRute());
        holder.tvLine2.setText("Jadwal: " + tiket.getJadwal() + " | Harga: " + tiket.getHarga());
        // Tidak ada klik item → aman
    }

    @Override
    public int getItemCount() {
        return tiketList.size();
    }

    public void filter(String text) {
        tiketList.clear();
        if (text.isEmpty()) {
            tiketList.addAll(tiketListFull);
        } else {
            text = text.toLowerCase();
            for (Tiket item : tiketListFull) {
                if (item.getNama().toLowerCase().contains(text) ||
                        item.getRute().toLowerCase().contains(text) ||
                        item.getJadwal().toLowerCase().contains(text)) {
                    tiketList.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }

    static class TiketViewHolder extends RecyclerView.ViewHolder {
        TextView tvLine1, tvLine2;

        TiketViewHolder(View itemView) {
            super(itemView);
            tvLine1 = itemView.findViewById(android.R.id.text1);
            tvLine2 = itemView.findViewById(android.R.id.text2);
        }
    }
}
