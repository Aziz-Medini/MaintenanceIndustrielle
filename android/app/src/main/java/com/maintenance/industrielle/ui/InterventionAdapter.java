package com.maintenance.industrielle.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.model.Intervention;

import java.util.ArrayList;
import java.util.List;

public class InterventionAdapter extends RecyclerView.Adapter<InterventionAdapter.ViewHolder> {

    public interface OnInterventionClickListener {
        void onInterventionClick(Intervention intervention);
    }

    private final List<Intervention> interventions = new ArrayList<>();
    private OnInterventionClickListener listener;

    public void setInterventions(List<Intervention> data) {
        interventions.clear();
        if (data != null) interventions.addAll(data);
        notifyDataSetChanged();
    }

    public void setOnInterventionClickListener(OnInterventionClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_intervention, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Intervention i = interventions.get(position);
        holder.txtTitre.setText(i.getTitre());
        holder.txtMachine.setText(i.getCodeMachine() + " — " + i.getMachine());
        holder.txtDate.setText(i.getDatePlanifiee());
        holder.txtType.setText(i.getTypeIntervention());
        holder.txtPriorite.setText("Priorité : " + i.getPriorite());
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onInterventionClick(i);
        });
    }

    @Override
    public int getItemCount() {
        return interventions.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitre, txtMachine, txtDate, txtType, txtPriorite;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitre = itemView.findViewById(R.id.txtTitre);
            txtMachine = itemView.findViewById(R.id.txtMachine);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtType = itemView.findViewById(R.id.txtType);
            txtPriorite = itemView.findViewById(R.id.txtPriorite);
        }
    }
}
