package com.maintenance.industrielle.ui;

import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import com.maintenance.industrielle.R;

/**
 * Utilitaire de navigation : bouton "Retour au menu" présent sur tous les écrans secondaires.
 */
public final class MenuNavigation {

    private MenuNavigation() {}

    /**
     * Branche le clic sur btnRetourMenu (layout include_retour_menu.xml).
     * CLEAR_TOP : réaffiche MainActivity sans empiler plusieurs menus.
     */
    public static void setupRetourMenu(AppCompatActivity activity) {
        activity.findViewById(R.id.btnRetourMenu).setOnClickListener(v -> {
            Intent intent = new Intent(activity, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            activity.startActivity(intent);
            activity.finish();
        });
    }
}
