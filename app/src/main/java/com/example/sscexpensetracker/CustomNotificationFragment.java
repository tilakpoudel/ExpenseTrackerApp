package com.example.sscexpensetracker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * CustomNotificationFragment is a reusable notification banner fragment
 * that can be embedded on any screen (e.g. Expense Tracker Dashboard).
 */
public class CustomNotificationFragment extends Fragment {

    private String title = "Alert";
    private String message = "Notification message.";

    public void setNotificationContent(String title, String message) {
        this.title = title;
        this.message = message;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_custom_notification, container, false);

        TextView tvTitle = view.findViewById(R.id.tvNotifTitle);
        TextView tvMessage = view.findViewById(R.id.tvNotifMessage);
        Button btnClose = view.findViewById(R.id.btnCloseNotif);

        if (tvTitle != null) tvTitle.setText(title);
        if (tvMessage != null) tvMessage.setText(message);

        if (btnClose != null) {
            btnClose.setOnClickListener(v -> {
                if (getParentFragmentManager() != null) {
                    getParentFragmentManager().beginTransaction()
                            .remove(CustomNotificationFragment.this)
                            .commit();
                }
            });
        }

        return view;
    }
}
