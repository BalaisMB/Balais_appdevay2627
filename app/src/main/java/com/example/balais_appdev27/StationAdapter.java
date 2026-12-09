package com.example.balais_appdev27;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.balais_appdev27.databinding.ItemStationCardBinding;

import java.util.ArrayList;
import java.util.List;

public class StationAdapter extends RecyclerView.Adapter<StationAdapter.StationViewHolder> {

    public interface OnStationClickListener {
        void onStationClick(WorkStation station);
    }

    private static final int COLOR_READY = Color.parseColor("#2E7D32");
    private static final int COLOR_NEEDS_CHECK = Color.parseColor("#ED6C02");
    private static final int COLOR_ISSUE_LOGGED = Color.parseColor("#D32F2F");
    private static final int COLOR_DEFAULT = Color.parseColor("#424242");

    private final List<WorkStation> items = new ArrayList<>();
    private final OnStationClickListener listener;

    public StationAdapter(OnStationClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<WorkStation> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemStationCardBinding rowBinding = ItemStationCardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new StationViewHolder(rowBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull StationViewHolder holder, int position) {
        WorkStation station = items.get(position);
        if (station == null) {
            return;
        }

        String code = station.getStationCode() != null ? station.getStationCode() : "";
        String room = station.getLabRoom() != null ? station.getLabRoom() : "";
        String status = station.getStatus() != null ? station.getStatus() : "";
        String note = station.getIssueNote() != null ? station.getIssueNote() : "";

        holder.binding.tvCardStationName.setText(code + " - " + room);
        holder.binding.tvCardStatus.setText("Status: " + status);
        holder.binding.tvCardNote.setText(note);

        String trimmedStatus = status.trim();
        if ("Ready".equalsIgnoreCase(trimmedStatus)) {
            holder.binding.tvCardStatus.setTextColor(COLOR_READY);
        } else if ("Needs Check".equalsIgnoreCase(trimmedStatus)) {
            holder.binding.tvCardStatus.setTextColor(COLOR_NEEDS_CHECK);
        } else if ("Issue Logged".equalsIgnoreCase(trimmedStatus)) {
            holder.binding.tvCardStatus.setTextColor(COLOR_ISSUE_LOGGED);
        } else {
            holder.binding.tvCardStatus.setTextColor(COLOR_DEFAULT);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onStationClick(station);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class StationViewHolder extends RecyclerView.ViewHolder {
        final ItemStationCardBinding binding;

        StationViewHolder(@NonNull ItemStationCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}