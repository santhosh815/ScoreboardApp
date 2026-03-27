package com.example.scoreboardapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditActivity extends AppCompatActivity {

    EditText nameEdit, scoreEdit;
    Button saveBtn, cancelBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        nameEdit = findViewById(R.id.nameEdit);
        scoreEdit = findViewById(R.id.scoreEdit);
        saveBtn = findViewById(R.id.saveBtn);
        cancelBtn = findViewById(R.id.cancelBtn);

        // 🔥 GET DATA FOR EDIT
        int position = getIntent().getIntExtra("position", -1);

        if (position != -1) {
            String name = getIntent().getStringExtra("name");
            int score = getIntent().getIntExtra("score", 0);

            nameEdit.setText(name);
            scoreEdit.setText(String.valueOf(score));
        }

        // ✅ SAVE BUTTON
        saveBtn.setOnClickListener(v -> {

            String name = nameEdit.getText().toString().trim();
            String scoreStr = scoreEdit.getText().toString().trim();

            if (name.isEmpty() || scoreStr.isEmpty()) return;

            int score = Integer.parseInt(scoreStr);

            int pos = getIntent().getIntExtra("position", -1);

            if (pos != -1) {
                // ✅ UPDATE
                MainActivity.list.set(pos, new Player(name, score));
            } else {
                // ✅ ADD
                MainActivity.list.add(new Player(name, score));
            }

            finish();
        });

        // ❌ CANCEL
        cancelBtn.setOnClickListener(v -> finish());
    }
}