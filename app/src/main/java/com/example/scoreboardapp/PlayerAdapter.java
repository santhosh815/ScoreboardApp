package com.example.scoreboardapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.ViewHolder> {

    ArrayList<Player> list;
    Context context;

    public PlayerAdapter(ArrayList<Player> list, Context context) {
        this.list = list;
        this.context = context;
    }

    // 🔥 VIEW HOLDER (FULL FIXED)
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView nameText, scoreText;
        ImageButton editBtn, deleteBtn;

        public ViewHolder(View itemView) {
            super(itemView);

            nameText = itemView.findViewById(R.id.nameText);
            scoreText = itemView.findViewById(R.id.scoreText);
            editBtn = itemView.findViewById(R.id.editBtn);
            deleteBtn = itemView.findViewById(R.id.deleteBtn);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_player, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Player player = list.get(position);

        holder.nameText.setText(player.getName());
        holder.scoreText.setText(String.valueOf(player.getScore()));

        // ✏️ EDIT
        holder.editBtn.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditActivity.class);
            intent.putExtra("position", holder.getAdapterPosition());
            intent.putExtra("name", player.getName());
            intent.putExtra("score", player.getScore());
            context.startActivity(intent);
        });

        // 🗑 DELETE
        holder.deleteBtn.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            list.remove(pos);
            notifyItemRemoved(pos);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}