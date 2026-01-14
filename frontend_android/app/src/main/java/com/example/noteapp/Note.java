package com.example.noteapp;

public class Note {
    private Long id;
    private String title;
    private String content;

    // Constructors, getters, and setters
    public Note() {
    }
    public Note(String title,String content){
        this.title=title;
        this.content=content;
    }
    public Long getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getContent(){
        return content;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public void setContent(String content){
        this.content=content;
    }
}
