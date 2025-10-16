package com.example.todo.model;

public class Task {
    private Integer id;
    private String title;
    private boolean done;

    public Task() {}

    public Task(Integer id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }
}
