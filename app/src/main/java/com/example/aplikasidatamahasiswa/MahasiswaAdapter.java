package com.example.aplikasidatamahasiswa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MahasiswaAdapter extends RecyclerView.Adapter<MahasiswaAdapter.ViewHolder> {

    ArrayList<Mahasiswa> listMahasiswa;

    public MahasiswaAdapter(ArrayList<Mahasiswa> listMahasiswa) {
        this.listMahasiswa = listMahasiswa;
    }

    // CLICK INTERFACE
    public interface OnItemClick {
        void onClick(Mahasiswa m);
    }

    OnItemClick listener;

    public void setOnItemClick(OnItemClick listener) {
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNama, tvNim, tvJurusan;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama = itemView.findViewById(R.id.etNama);
            tvNim = itemView.findViewById(R.id.etNim);
            tvJurusan = itemView.findViewById(R.id.etJurusan);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mahasiswa, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Mahasiswa m = listMahasiswa.get(position);

        holder.tvNama.setText(m.getNama());
        holder.tvNim.setText("NIM: " + m.getNim());
        holder.tvJurusan.setText("Jurusan: " + m.getJurusan());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onClick(m);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listMahasiswa.size();
    }
}