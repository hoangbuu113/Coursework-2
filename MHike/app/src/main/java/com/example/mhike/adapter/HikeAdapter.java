package com.example.mhike.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhike.R;
import com.example.mhike.model.Hike;

import java.util.ArrayList;
import java.util.List;

public class HikeAdapter extends RecyclerView.Adapter<HikeAdapter.HikeViewHolder> {

    public interface OnHikeClickListener {
        void onHikeClick(Hike hike);
        void onHikeLongClick(Hike hike);
    }

    private List<Hike> hikes = new ArrayList<>();
    private final OnHikeClickListener listener;

    public HikeAdapter(List<Hike> hikes, OnHikeClickListener listener) {
        if (hikes != null) {
            this.hikes = hikes;
        }
        this.listener = listener;
    }

    public void updateData(List<Hike> newHikes) {
        this.hikes = (newHikes != null) ? newHikes : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HikeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hike, parent, false);
        return new HikeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HikeViewHolder holder, int position) {
        Hike hike = hikes.get(position);
        holder.bind(hike);
    }

    @Override
    public int getItemCount() {
        return hikes.size();
    }

    class HikeViewHolder extends RecyclerView.ViewHolder {

        TextView tvHikeName;
        TextView tvHikeInfo;

        HikeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHikeName = itemView.findViewById(R.id.tvHikeName);
            tvHikeInfo = itemView.findViewById(R.id.tvHikeInfo);
        }

        void bind(final Hike hike) {
            tvHikeName.setText(hike.getName());

            String info = hike.getLocation()
                    + " — " + hike.getDate()
                    + " — " + hike.getDifficulty();
            tvHikeInfo.setText(info);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onHikeClick(hike);
                }
            });

            itemView.setOnLongClickListener(v -> {
                if (listener != null) {
                    listener.onHikeLongClick(hike);
                }
                return true;
            });
        }
    }
}
