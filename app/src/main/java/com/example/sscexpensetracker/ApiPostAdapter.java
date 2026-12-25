package com.example.sscexpensetracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * ApiPostAdapter connects remote API list data (ApiPostItem) to the RecyclerView (Unit 7).
 */
public class ApiPostAdapter extends RecyclerView.Adapter<ApiPostAdapter.ApiPostViewHolder> {

    private final List<ApiPostItem> postList;
    private OnItemLongClickListener longClickListener;

    public interface OnItemLongClickListener {
        void onItemLongClick(ApiPostItem item, int position);
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    public ApiPostAdapter(List<ApiPostItem> postList) {
        this.postList = postList;
    }

    @NonNull
    @Override
    public ApiPostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_api_row, parent, false);
        return new ApiPostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ApiPostViewHolder holder, int position) {
        ApiPostItem item = postList.get(position);
        holder.tvTitle.setText(item.getId() + ". " + item.getTitle());
        holder.tvBody.setText(item.getBody());

        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onItemLongClick(item, position);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return postList != null ? postList.size() : 0;
    }

    public static class ApiPostViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvBody;

        public ApiPostViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvApiRowTitle);
            tvBody = itemView.findViewById(R.id.tvApiRowBody);
        }
    }
}
