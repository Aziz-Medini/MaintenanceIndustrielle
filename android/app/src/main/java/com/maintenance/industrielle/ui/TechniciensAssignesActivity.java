package com.maintenance.industrielle.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.api.ApiClient;
import com.maintenance.industrielle.model.ClotureInterventionRequest;
import com.maintenance.industrielle.model.Intervention;
import com.maintenance.industrielle.model.Technicien;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Détail intervention : techniciens (GET techniciens) + clôture (POST cloturer).
 * Reçoit intervention_id et titre via Intent depuis PlanningActivity.
 */
public class TechniciensAssignesActivity extends AppCompatActivity {

    public static final String EXTRA_INTERVENTION_ID = "intervention_id";
    public static final String EXTRA_INTERVENTION_TITRE = "intervention_titre";

    private TechnicienAdapter adapter;
    private int interventionId = -1;
    private Integer technicienResponsableId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_techniciens_assignes);
        MenuNavigation.setupRetourMenu(this);

        interventionId = getIntent().getIntExtra(EXTRA_INTERVENTION_ID, -1);
        String titre = getIntent().getStringExtra(EXTRA_INTERVENTION_TITRE);

        TextView txtTitre = findViewById(R.id.txtInterventionTitre);
        txtTitre.setText(titre != null ? titre : "Intervention");

        EditText editCommentaire = findViewById(R.id.editCommentaireCloture);
        Button btnCloturer = findViewById(R.id.btnCloturer);

        RecyclerView recycler = findViewById(R.id.recyclerTechniciens);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TechnicienAdapter();
        recycler.setAdapter(adapter);

        btnCloturer.setOnClickListener(v -> cloturerIntervention(editCommentaire));

        if (interventionId > 0) {
            chargerTechniciens(interventionId);
        }
    }

    private void chargerTechniciens(int interventionId) {
        ApiClient.getApi().getTechniciensAssignes(interventionId).enqueue(new Callback<List<Technicien>>() {
            @Override
            public void onResponse(Call<List<Technicien>> call, Response<List<Technicien>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setTechniciens(response.body());
                    if (!response.body().isEmpty()) {
                        technicienResponsableId = response.body().get(0).getId();
                    }
                } else {
                    Toast.makeText(TechniciensAssignesActivity.this,
                            "Aucun technicien ou erreur", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Technicien>> call, Throwable t) {
                Toast.makeText(TechniciensAssignesActivity.this,
                        "Réseau : " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cloturerIntervention(EditText editCommentaire) {
        if (interventionId <= 0) return;

        String commentaire = editCommentaire.getText().toString().trim();
        ClotureInterventionRequest request = new ClotureInterventionRequest(
                technicienResponsableId,
                commentaire.isEmpty() ? null : commentaire
        );

        ApiClient.getApi().cloturerIntervention(interventionId, request)
                .enqueue(new Callback<Intervention>() {
                    @Override
                    public void onResponse(Call<Intervention> call, Response<Intervention> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(TechniciensAssignesActivity.this,
                                    "Intervention clôturée", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(TechniciensAssignesActivity.this,
                                    "Erreur clôture", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<Intervention> call, Throwable t) {
                        Toast.makeText(TechniciensAssignesActivity.this,
                                "Réseau : " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
