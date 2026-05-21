package com.maintenance.industrielle.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.maintenance.industrielle.R;
import com.maintenance.industrielle.api.ApiClient;
import com.maintenance.industrielle.model.Machine;
import com.maintenance.industrielle.model.Panne;
import com.maintenance.industrielle.model.PanneRequest;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/** Formulaire de signalement → POST /api/pannes (PanneRequest en JSON). */
public class SignalementPanneActivity extends AppCompatActivity {

    private final List<Machine> machines = new ArrayList<>();
    private Spinner spinnerMachine;
    private EditText editTitre, editDescription, editSignalePar;
    private Spinner spinnerGravite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signalement_panne);
        MenuNavigation.setupRetourMenu(this);

        spinnerMachine = findViewById(R.id.spinnerMachine);
        editTitre = findViewById(R.id.editTitre);
        editDescription = findViewById(R.id.editDescription);
        editSignalePar = findViewById(R.id.editSignalePar);
        spinnerGravite = findViewById(R.id.spinnerGravite);
        Button btnEnvoyer = findViewById(R.id.btnEnvoyer);

        ArrayAdapter<String> graviteAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"faible", "moyenne", "critique"});
        graviteAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGravite.setAdapter(graviteAdapter);

        chargerMachinesPourSpinner();
        btnEnvoyer.setOnClickListener(v -> envoyerPanne());
    }

    private void chargerMachinesPourSpinner() {
        ApiClient.getApi().getMachines().enqueue(new Callback<List<Machine>>() {
            @Override
            public void onResponse(Call<List<Machine>> call, Response<List<Machine>> response) {
                if (!response.isSuccessful() || response.body() == null) return;
                machines.clear();
                machines.addAll(response.body());
                List<String> labels = new ArrayList<>();
                for (Machine m : machines) {
                    labels.add(m.getCodeMachine() + " - " + m.getNom());
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(SignalementPanneActivity.this,
                        android.R.layout.simple_spinner_item, labels);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinnerMachine.setAdapter(adapter);
            }

            @Override
            public void onFailure(Call<List<Machine>> call, Throwable t) {
                Toast.makeText(SignalementPanneActivity.this,
                        "Impossible de charger les machines", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void envoyerPanne() {
        if (machines.isEmpty()) return;

        int index = spinnerMachine.getSelectedItemPosition();
        Machine machine = machines.get(index);
        String titre = editTitre.getText().toString().trim();
        if (titre.isEmpty()) {
            editTitre.setError("Titre obligatoire");
            return;
        }

        PanneRequest request = new PanneRequest(
                machine.getId(),
                titre,
                editDescription.getText().toString().trim(),
                spinnerGravite.getSelectedItem().toString(),
                editSignalePar.getText().toString().trim()
        );

        ApiClient.getApi().signalerPanne(request).enqueue(new Callback<Panne>() {
            @Override
            public void onResponse(Call<Panne> call, Response<Panne> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(SignalementPanneActivity.this,
                            "Panne signalée", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(SignalementPanneActivity.this,
                            "Erreur serveur", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Panne> call, Throwable t) {
                Toast.makeText(SignalementPanneActivity.this,
                        t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
