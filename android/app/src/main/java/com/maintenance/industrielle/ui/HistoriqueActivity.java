package com.maintenance.industrielle.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.api.ApiClient;
import com.maintenance.industrielle.model.HistoriqueMaintenance;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Écran historique : appelle GET /api/historique avec filtre optionnel par code machine.
 * Utilise HistoriqueAdapter pour afficher les lignes dans un RecyclerView.
 */
public class HistoriqueActivity extends AppCompatActivity {

    private HistoriqueAdapter adapter;
    private EditText editCodeMachine;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historique);
        MenuNavigation.setupRetourMenu(this);

        editCodeMachine = findViewById(R.id.editCodeMachine);
        Button btnFiltrer = findViewById(R.id.btnFiltrer);
        RecyclerView recycler = findViewById(R.id.recyclerHistorique);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new HistoriqueAdapter();
        recycler.setAdapter(adapter);

        btnFiltrer.setOnClickListener(v -> chargerHistorique());
        chargerHistorique();
    }

    /** Appel API asynchrone Retrofit : enqueue() + Callback onResponse/onFailure */
    private void chargerHistorique() {
        String code = editCodeMachine.getText().toString().trim();
        String param = code.isEmpty() ? null : code; // null = tout l'historique côté backend

        ApiClient.getApi().getHistorique(param).enqueue(new Callback<List<HistoriqueMaintenance>>() {
            @Override
            public void onResponse(Call<List<HistoriqueMaintenance>> call,
                                   Response<List<HistoriqueMaintenance>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setItems(response.body());
                } else {
                    Toast.makeText(HistoriqueActivity.this,
                            "Erreur chargement historique", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<HistoriqueMaintenance>> call, Throwable t) {
                Toast.makeText(HistoriqueActivity.this,
                        "Réseau : " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
