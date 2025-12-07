package com.example.visit;

import android.view.View;
import android.widget.TextView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import java.util.ArrayList;

public class ProgressManager {

    private final CircularProgressIndicator progressIndicator;
    private final TextView progressText;

    public ProgressManager(View rootView) {
        progressIndicator = rootView.findViewById(R.id.progress_indicator);
        progressText = rootView.findViewById(R.id.progress_text);
    }

    /**
     * Metoda oblicza postęp na podstawie listy atrakcji i aktualizuje UI.
     * @param attractions Lista wszystkich atrakcji (odwiedzonych i nieodwiedzonych)
     */
    public void updateProgress(ArrayList<Attraction> attractions) {
        if (attractions == null || attractions.isEmpty()) {
            if (progressText != null) progressText.setText("0/0");
            if (progressIndicator != null) progressIndicator.setProgress(0);
            return;
        }

        int total = attractions.size();
        int visitedCount = 0;

        for (Attraction a : attractions) {
            if (a.isVisited) {
                visitedCount++;
            }
        }

        if (progressText != null) {
            progressText.setText(visitedCount + "/" + total);
        }

        if (progressIndicator != null) {
            int percentage = (int) (((double) visitedCount / total) * 100);
            progressIndicator.setProgress(percentage);
        }
    }
}