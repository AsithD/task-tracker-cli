package com.asith.tasktracker;

import java.time.Instant;
import java.util.UUID;

public class Task {
    private String id;
    private String title;
    private boolean done;
    private long createdAtEpochMs;

    public Task() {
        // For Gson
    }

    public Task(String title) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.done = false;
        this.createdAtEpochMs = Instant.now().toEpochMilli();
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public boolean isDone() { return done; }
    public long getCreatedAtEpochMs() { return createdAtEpochMs; }

    public void setTitle(String title) { this.title = title; }
    public void setDone(boolean done) { this.done = done; }
}
