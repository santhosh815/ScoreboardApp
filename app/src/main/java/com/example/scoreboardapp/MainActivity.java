package com.example.scoreboardapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    EditText etName, etScore;
    Button btnAdd, btnClear;
    RecyclerView recyclerView;

    ArrayList<Player> list;
    PlayerAdapter adapter;

    int editIndex = -1;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etScore = findViewById(R.id.etScore);
        btnAdd = findViewById(R.id.btnAdd);
        btnClear = findViewById(R.id.btnClear);
        recyclerView = findViewById(R.id.recyclerView);

        list = new ArrayList<>();

        adapter = new PlayerAdapter(this, list);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String scoreStr = etScore.getText().toString();

            if (name.isEmpty()) {
                etName.setError("Enter name");
                return;
            }

            if (scoreStr.isEmpty()) {
                etScore.setError("Enter score");
                return;
            }

            int score = Integer.parseInt(scoreStr);

            if (editIndex == -1) {
                list.add(new Player(name, score));
                Toast.makeText(this, "Player Added", Toast.LENGTH_SHORT).show();
            } else {
                list.set(editIndex, new Player(name, score));
                editIndex = -1;
                Toast.makeText(this, "Player Updated", Toast.LENGTH_SHORT).show();
            }

            Collections.sort(list, (p1, p2) -> Integer.compare(p2.score, p1.score));

            adapter.notifyDataSetChanged();

            etName.setText("");
            etScore.setText("");
        });

        btnClear.setOnClickListener(v -> {
            etName.setText("");
            etScore.setText("");
            editIndex = -1;
        });
    }

    public void editPlayer(int pos) {
        Player p = list.get(pos);

        etName.setText(p.name);
        etScore.setText(String.valueOf(p.score));

        editIndex = pos;
    }

    public void deletePlayer(int pos) {
        list.remove(pos);
        adapter.notifyDataSetChanged();
    }
}