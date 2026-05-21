package com.maintenance.industrielle.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.api.ApiClient;
import com.maintenance.industrielle.model.Panne;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/** Pannes actives (GET /api/pannes). Recharge les données à chaque onResume(). */
public class PannesOuvertesActivity extends AppCompatActivity {

    private PanneAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pannes_ouvertes);
        MenuNavigation.setupRetourMenu(this);

        RecyclerView recycler = findViewById(R.id.recyclerPannes);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PanneAdapter();
        recycler.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        chargerPannes();
    }

    private void chargerPannes() {
        ApiClient.getApi().getPannesOuvertes().enqueue(new Callback<List<Panne>>() {
            @Override
            public void onResponse(Call<List<Panne>> call, Response<List<Panne>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setPannes(response.body());
                } else {
                    Toast.makeText(PannesOuvertesActivity.this,
                            "Erreur chargement pannes", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Panne>> call, Throwable t) {
                Toast.makeText(PannesOuvertesActivity.this,
                        "Réseau : " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
