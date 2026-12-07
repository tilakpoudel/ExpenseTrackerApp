package com.example.sscexpensetracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * ExpenseAdapter connects list data (ExpenseItem) to the RecyclerView (Unit 6).
 * Implements ViewHolder pattern for efficient view reuse.
 */
public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private final List<ExpenseItem> expenseList;

    public ExpenseAdapter(List<ExpenseItem> expenseList) {
        this.expenseList = expenseList;
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate item_expense_row.xml for each row item
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_expense_row, parent, false);
        return new ExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        // Bind data from ExpenseItem to ViewHolder UI widgets
        ExpenseItem item = expenseList.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvCategory.setText(item.getCategory() + " • " + item.getDate());
        holder.tvAmount.setText("-$" + item.getAmount());
    }

    @Override
    public int getItemCount() {
        return expenseList != null ? expenseList.size() : 0;
    }

    /**
     * ViewHolder caches view references to avoid expensive findViewById calls during scrolling.
     */
    public static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvCategory, tvAmount;

        public ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvRowTitle);
            tvCategory = itemView.findViewById(R.id.tvRowCategory);
            tvAmount = itemView.findViewById(R.id.tvRowAmount);
        }
    }
}
