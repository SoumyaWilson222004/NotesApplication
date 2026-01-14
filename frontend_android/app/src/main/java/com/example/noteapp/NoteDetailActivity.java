package com.example.noteapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NoteDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_detail);

        TextView titleView = findViewById(R.id.detailTitle);
        TextView contentView = findViewById(R.id.detailContent);

        // Get data from the Intent
        String title = getIntent().getStringExtra("note_title");
        String content = getIntent().getStringExtra("note_content");

        titleView.setText(title);
        contentView.setText(content);
    }
}
