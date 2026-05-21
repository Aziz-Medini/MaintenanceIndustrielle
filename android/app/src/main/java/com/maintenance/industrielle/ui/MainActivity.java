package com.maintenance.industrielle.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.maintenance.industrielle.R;

/**
 * Écran d'accueil : menu de navigation vers les 5 fonctionnalités.
 * Point de départ de l'application (LAUNCHER dans AndroidManifest).
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Chaque bouton ouvre une Activity dédiée (pattern Intent)
        findViewById(R.id.btnMachines).setOnClickListener(v ->
                startActivity(new Intent(this, MachineListActivity.class)));
        findViewById(R.id.btnPannesOuvertes).setOnClickListener(v ->
                startActivity(new Intent(this, PannesOuvertesActivity.class)));
        findViewById(R.id.btnPannes).setOnClickListener(v ->
                startActivity(new Intent(this, SignalementPanneActivity.class)));
        findViewById(R.id.btnPlanning).setOnClickListener(v ->
                startActivity(new Intent(this, PlanningActivity.class)));
        findViewById(R.id.btnHistorique).setOnClickListener(v ->
                startActivity(new Intent(this, HistoriqueActivity.class)));
    }
}
