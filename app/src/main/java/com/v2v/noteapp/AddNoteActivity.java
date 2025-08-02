package com.v2v.noteapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    EditText editNote;
    Button saveNoteButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        editNote = findViewById(R.id.editNote);
        saveNoteButton = findViewById(R.id.saveNoteButton);

        saveNoteButton.setOnClickListener(v -> {
            String note = editNote.getText().toString();
            Intent resultIntent = new Intent();
            resultIntent.putExtra("note", note);
            setResult(Activity.RESULT_OK, resultIntent);
            finish();
        });
    }
}
