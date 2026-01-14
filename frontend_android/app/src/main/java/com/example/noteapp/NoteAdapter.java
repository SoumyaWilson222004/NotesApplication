package com.example.noteapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder>{
    private List<Note> noteList;
    private OnNoteClickListener listener;

    public interface OnNoteClickListener{
        void onNoteClick(Note note);
    }
    public NoteAdapter(List<Note> noteList,OnNoteClickListener listener){
        this.noteList=noteList;
        this.listener=listener;
    }
    public Note getNoteAt(int position) {
        return noteList.get(position);
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.item_note,parent,false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        // This is where we put the data into the text boxes
        Note currentNote = noteList.get(position);
        holder.title.setText(currentNote.getTitle());
        holder.content.setText(currentNote.getContent());

        holder.itemView.setOnClickListener(v -> {
            if(listener!=null){
                listener.onNoteClick(currentNote);
            }
        });
    }
    @Override
    public int getItemCount(){
        return noteList.size();
    }
    public static class NoteViewHolder extends RecyclerView.ViewHolder{
        TextView title,content;
        public NoteViewHolder(@NonNull View itemView){
            super(itemView);
            title=itemView.findViewById(R.id.textTitle);
            content=itemView.findViewById(R.id.textContent);
        }
    }

}
