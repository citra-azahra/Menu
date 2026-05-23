package com.example.menu;

public class Task {

    private int id;
    private String title;
    private String date;
    private boolean done;

    public Task(int id, String title, String date, boolean done) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.done = done;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public boolean isDone() {
        return done;
    }
}