package com.maintenance.industrielle.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.model.Panne;

import java.util.ArrayList;
import java.util.List;

public class PanneAdapter extends RecyclerView.Adapter<PanneAdapter.ViewHolder> {

    private final List<Panne> pannes = new ArrayList<>();

    public void setPannes(List<Panne> data) {
        pannes.clear();
        if (data != null) pannes.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_panne, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Panne p = pannes.get(position);
        holder.txtTitre.setText(p.getTitre());
        holder.txtMachine.setText(p.getCodeMachine() + " — " + p.getMachine());
        holder.txtGraviteStatut.setText(p.getGravite() + " · " + p.getStatut());
        holder.txtDate.setText(p.getDateSignalement() != null ? p.getDateSignalement() : "");
        String signalePar = p.getSignalePar();
        holder.txtSignalePar.setText(
                signalePar != null && !signalePar.isEmpty() ? "Signalé par : " + signalePar : "");
    }

    @Override
    public int getItemCount() {
        return pannes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitre, txtMachine, txtGraviteStatut, txtDate, txtSignalePar;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitre = itemView.findViewById(R.id.txtTitre);
            txtMachine = itemView.findViewById(R.id.txtMachine);
            txtGraviteStatut = itemView.findViewById(R.id.txtGraviteStatut);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtSignalePar = itemView.findViewById(R.id.txtSignalePar);
        }
    }
}
