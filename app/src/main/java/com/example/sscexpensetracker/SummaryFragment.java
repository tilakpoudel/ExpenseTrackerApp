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
 * SummaryFragment represents the summary tab inside the Fragment demonstration.
 */
public class SummaryFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        TextView tv = new TextView(getContext());
        tv.setText("📊 Summary Fragment\n\nTotal Spent This Month: $1,250.00\nRemaining Budget: $1,750.00");
        tv.setTextSize(16f);
        tv.setPadding(32, 32, 32, 32);
        tv.setTextColor(getResources().getColor(R.color.text_dark));
        return tv;
    }
}
