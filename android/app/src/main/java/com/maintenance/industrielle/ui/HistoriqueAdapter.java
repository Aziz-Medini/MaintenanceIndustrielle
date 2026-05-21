package com.maintenance.industrielle.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.model.HistoriqueMaintenance;

import java.util.ArrayList;
import java.util.List;

/** Adapter RecyclerView : lie chaque ligne HistoriqueMaintenance aux TextView du layout item_historique. */
public class HistoriqueAdapter extends RecyclerView.Adapter<HistoriqueAdapter.ViewHolder> {

    private final List<HistoriqueMaintenance> items = new ArrayList<>();

    public void setItems(List<HistoriqueMaintenance> data) {
        items.clear();
        if (data != null) items.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historique, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HistoriqueMaintenance h = items.get(position);
        holder.txtDate.setText(h.getDateAction());
        holder.txtMachine.setText(h.getCodeMachine() + " — " + h.getNomMachine());
        holder.txtIntervention.setText(h.getInterventionTitre());
        holder.txtAction.setText(h.getAction());
        holder.txtTechnicien.setText(
                h.getTechnicien() != null ? h.getTechnicien() : "—");
        String commentaire = h.getCommentaire();
        if (commentaire != null && !commentaire.isEmpty()) {
            holder.txtCommentaire.setVisibility(View.VISIBLE);
            holder.txtCommentaire.setText(commentaire);
        } else {
            holder.txtCommentaire.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtDate, txtMachine, txtIntervention, txtAction, txtTechnicien, txtCommentaire;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtMachine = itemView.findViewById(R.id.txtMachine);
            txtIntervention = itemView.findViewById(R.id.txtIntervention);
            txtAction = itemView.findViewById(R.id.txtAction);
            txtTechnicien = itemView.findViewById(R.id.txtTechnicien);
            txtCommentaire = itemView.findViewById(R.id.txtCommentaire);
        }
    }
}
