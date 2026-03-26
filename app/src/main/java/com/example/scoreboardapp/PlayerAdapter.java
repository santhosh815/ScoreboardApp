package com.example.scoreboardapp;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.ViewHolder> {

    Activity activity;
    ArrayList<Player> list;

    public PlayerAdapter(Activity activity, ArrayList<Player> list) {
        this.activity = activity;
        this.list = list;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(activity).inflate(R.layout.item_player, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Player p = list.get(position);

        holder.txtName.setText(p.name);
        holder.txtScore.setText("Score: " + p.score);

        // Medal
        if (position == 0) holder.txtRank.setText("🥇");
        else if (position == 1) holder.txtRank.setText("🥈");
        else if (position == 2) holder.txtRank.setText("🥉");
        else holder.txtRank.setText(String.valueOf(position + 1));

        holder.btnEdit.setOnClickListener(v -> {
            ((MainActivity) activity).editPlayer(position);
        });

        holder.btnDelete.setOnClickListener(v -> {
            ((MainActivity) activity).deletePlayer(position);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtName, txtScore, txtRank;
        Button btnEdit, btnDelete;

        public ViewHolder(View itemView) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtName);
            txtScore = itemView.findViewById(R.id.txtScore);
            txtRank = itemView.findViewById(R.id.txtRank);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}