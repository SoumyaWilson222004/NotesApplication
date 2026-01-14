package com.example.noteapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private NoteAdapter adapter;
    private static final String TAG = "NoteAppDebug";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize RecyclerView
        recyclerView = findViewById(R.id.recyclerViewNotes);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 2. Setup Floating Action Button
        FloatingActionButton fab = findViewById(R.id.fabAddNote);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivity(intent);
        });

        // 3. Setup Swipe Logic
        setupSwipeToDelete();

        // 4. Initial Fetch
        fetchNotes();
    }

    @Override
    protected void onResume() {
        super.onResume();
        fetchNotes(); // Refresh list when returning to app
    }

    private void fetchNotes() {
        RetrofitClient.getNoteApi().getAllNotes().enqueue(new Callback<List<Note>>() {
            @Override
            public void onResponse(Call<List<Note>> call, Response<List<Note>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Pass a "new NoteAdapter.OnNoteClickListener" as the second argument
                    adapter = new NoteAdapter(response.body(), note -> {
                        // Open the Note Detail
                        Intent intent = new Intent(MainActivity.this, NoteDetailActivity.class);
                        intent.putExtra("note_id", note.getId());
                        intent.putExtra("note_title", note.getTitle());
                        intent.putExtra("note_content", note.getContent());
                        startActivity(intent);
                    });
                    recyclerView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Note>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error fetching notes", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupSwipeToDelete() {
        new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                final int position = viewHolder.getAdapterPosition();

                // Safety Check: Ensure adapter and position are valid to prevent immediate closing
                if (adapter == null || position == RecyclerView.NO_POSITION) {
                    fetchNotes();
                    return;
                }

                Note noteToDelete = adapter.getNoteAt(position);

                // Verify the ID exists
                if (noteToDelete == null || noteToDelete.getId() == null) {
                    Toast.makeText(MainActivity.this, "Error: Missing Note ID", Toast.LENGTH_SHORT).show();
                    fetchNotes();
                    return;
                }

                Log.d(TAG, "Attempting to delete ID: " + noteToDelete.getId());

                // Call API to delete from Spring Boot
                RetrofitClient.getNoteApi().deleteNote(noteToDelete.getId()).enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(MainActivity.this, "Note Deleted", Toast.LENGTH_SHORT).show();
                        } else {
                            // If 404 occurs, this toast will show instead of crashing
                            Log.e(TAG, "Delete Failed. Code: " + response.code());
                            Toast.makeText(MainActivity.this, "Server Error 404: Path not found", Toast.LENGTH_LONG).show();
                        }
                        fetchNotes(); // Refresh to sync UI back with the database
                    }

                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        Log.e(TAG, "Delete Network Failure: " + t.getMessage());
                        Toast.makeText(MainActivity.this, "Network Fail: Delete aborted", Toast.LENGTH_SHORT).show();
                        fetchNotes(); // Undo swipe by refreshing
                    }
                });
            }
        }).attachToRecyclerView(recyclerView);
    }
}