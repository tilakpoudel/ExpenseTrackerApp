package com.example.sscexpensetracker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * CategoryFragment represents the categories tab inside the Fragment demonstration.
 */
public class CategoryFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        TextView tv = new TextView(getContext());
        tv.setText("🏷️ Categories Breakdown\n\n• Food & Dining: $450.00\n• Transportation: $200.00\n• Utilities: $600.00");
        tv.setTextSize(16f);
        tv.setPadding(32, 32, 32, 32);
        tv.setTextColor(getResources().getColor(R.color.text_dark));
        return tv;
    }
}
