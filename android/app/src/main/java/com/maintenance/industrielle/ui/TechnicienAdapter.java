package com.maintenance.industrielle.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.model.Technicien;

import java.util.ArrayList;
import java.util.List;

public class TechnicienAdapter extends RecyclerView.Adapter<TechnicienAdapter.ViewHolder> {

    private final List<Technicien> techniciens = new ArrayList<>();

    public void setTechniciens(List<Technicien> data) {
        techniciens.clear();
        if (data != null) techniciens.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_technicien, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Technicien t = techniciens.get(position);
        holder.txtNom.setText(t.getNomComplet());
        holder.txtMatricule.setText(t.getMatricule());
        holder.txtRole.setText(t.getRoleAssignation());
    }

    @Override
    public int getItemCount() {
        return techniciens.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNom, txtMatricule, txtRole;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNom = itemView.findViewById(R.id.txtNom);
            txtMatricule = itemView.findViewById(R.id.txtMatricule);
            txtRole = itemView.findViewById(R.id.txtRole);
        }
    }
}
