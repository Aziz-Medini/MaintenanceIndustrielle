package com.maintenance.industrielle.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.api.ApiClient;
import com.maintenance.industrielle.model.Machine;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/** Liste des machines via GET /api/machines — RecyclerView + MachineAdapter. */
public class MachineListActivity extends AppCompatActivity {

    private MachineAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_machine_list);
        MenuNavigation.setupRetourMenu(this);

        RecyclerView recycler = findViewById(R.id.recyclerMachines);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MachineAdapter();
        recycler.setAdapter(adapter);

        chargerMachines();
    }

    private void chargerMachines() {
        ApiClient.getApi().getMachines().enqueue(new Callback<List<Machine>>() {
            @Override
            public void onResponse(Call<List<Machine>> call, Response<List<Machine>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setMachines(response.body());
                } else {
                    Toast.makeText(MachineListActivity.this,
                            "Erreur chargement machines", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Machine>> call, Throwable t) {
                Toast.makeText(MachineListActivity.this,
                        "Réseau : " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
