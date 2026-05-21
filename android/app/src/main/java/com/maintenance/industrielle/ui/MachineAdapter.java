package com.maintenance.industrielle.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.model.Machine;

import java.util.ArrayList;
import java.util.List;

public class MachineAdapter extends RecyclerView.Adapter<MachineAdapter.ViewHolder> {

    private final List<Machine> machines = new ArrayList<>();

    public void setMachines(List<Machine> data) {
        machines.clear();
        if (data != null) machines.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_machine, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Machine m = machines.get(position);
        holder.txtCode.setText(m.getCodeMachine());
        holder.txtNom.setText(m.getNom());
        holder.txtEmplacement.setText(m.getEmplacement());
        holder.txtStatut.setText(m.getStatut());
    }

    @Override
    public int getItemCount() {
        return machines.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtCode, txtNom, txtEmplacement, txtStatut;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCode = itemView.findViewById(R.id.txtCode);
            txtNom = itemView.findViewById(R.id.txtNom);
            txtEmplacement = itemView.findViewById(R.id.txtEmplacement);
            txtStatut = itemView.findViewById(R.id.txtStatut);
        }
    }
}
