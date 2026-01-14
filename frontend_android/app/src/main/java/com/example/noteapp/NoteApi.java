package com.example.noteapp;

import android.provider.ContactsContract;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface NoteApi {
    @GET("api/notes")
    Call<List<Note>> getAllNotes();
    @POST("api/notes")
    Call<Note> createNote(@Body Note note);
    @DELETE("api/notes/{id}")
    Call<Void> deleteNote(@Path("id") Long id);
}
