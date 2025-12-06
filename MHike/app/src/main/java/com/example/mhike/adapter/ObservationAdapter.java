package com.example.mhike.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhike.R;
import com.example.mhike.model.Observation;

import java.util.List;

public class ObservationAdapter extends RecyclerView.Adapter<ObservationAdapter.ObsViewHolder> {

    private List<Observation> items;
    private final OnObservationClickListener listener;

    // Listener interface
    public interface OnObservationClickListener {
        boolean onObservationLongClick(Observation obs);
    }

    // Constructor
    public ObservationAdapter(List<Observation> items, OnObservationClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    // ViewHolder class
    public static class ObsViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvTime, tvComments;

        public ObsViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvObsTitle);
            tvTime = itemView.findViewById(R.id.tvObsTime);
            tvComments = itemView.findViewById(R.id.tvObsComments);
        }
    }

    @NonNull
    @Override
    public ObsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_observation, parent, false);
        return new ObsViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ObsViewHolder holder, int position) {
        Observation o = items.get(position);

        holder.tvTitle.setText(o.getTitle());
        holder.tvTime.setText(o.getTime());
        holder.tvComments.setText(o.getComments() != null ? o.getComments() : "");

        holder.itemView.setOnLongClickListener(v -> listener.onObservationLongClick(o));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void updateData(List<Observation> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }
}
