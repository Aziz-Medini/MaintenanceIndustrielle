package com.maintenance.industrielle.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.api.ApiClient;
import com.maintenance.industrielle.model.Intervention;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Planning : GET /api/interventions/planning.
 * Clic sur une ligne → TechniciensAssignesActivity avec l'id intervention.
 */
public class PlanningActivity extends AppCompatActivity {

    private InterventionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planning);
        MenuNavigation.setupRetourMenu(this);

        RecyclerView recycler = findViewById(R.id.recyclerPlanning);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new InterventionAdapter();
        adapter.setOnInterventionClickListener(intervention -> {
            Intent intent = new Intent(PlanningActivity.this, TechniciensAssignesActivity.class);
            intent.putExtra(TechniciensAssignesActivity.EXTRA_INTERVENTION_ID, intervention.getId());
            intent.putExtra(TechniciensAssignesActivity.EXTRA_INTERVENTION_TITRE, intervention.getTitre());
            startActivity(intent);
        });
        recycler.setAdapter(adapter);

        chargerPlanning();
    }

    @Override
    protected void onResume() {
        super.onResume();
        chargerPlanning();
    }

    private void chargerPlanning() {
        ApiClient.getApi().getPlanning().enqueue(new Callback<List<Intervention>>() {
            @Override
            public void onResponse(Call<List<Intervention>> call, Response<List<Intervention>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setInterventions(response.body());
                } else {
                    Toast.makeText(PlanningActivity.this,
                            "Erreur chargement planning", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Intervention>> call, Throwable t) {
                Toast.makeText(PlanningActivity.this,
                        "Réseau : " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
