package com.example.dzienniktreningowy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TrainingAdapter extends RecyclerView.Adapter<TrainingAdapter.ViewHolder> {

    private ArrayList<Training> list;

    public TrainingAdapter(ArrayList<Training> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtDate, txtDifficulty, txtDuration;

        public ViewHolder(View v) {
            super(v);
            txtName = v.findViewById(R.id.itemName);
            txtDate = v.findViewById(R.id.itemDate);
            txtDifficulty = v.findViewById(R.id.itemDifficulty);
            txtDuration = v.findViewById(R.id.itemDuration);
        }
    }

    @Override
    public TrainingAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_training, parent, false);

        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder h, int pos) {
        Training t = list.get(pos);
        h.txtName.setText(t.name);
        h.txtDate.setText("Data: " + t.date);
        h.txtDifficulty.setText("Trudność: " + t.difficulty);
        h.txtDuration.setText("Czas: " + t.duration + " min");
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
