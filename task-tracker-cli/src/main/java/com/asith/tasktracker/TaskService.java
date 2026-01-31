package com.asith.tasktracker;

import java.util.List;
import java.util.Optional;

public class TaskService {
    private final TaskRepository repo;
    private final List<Task> tasks;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
        this.tasks = repo.load();
    }

    public List<Task> list() {
        return tasks;
    }

    public Task add(String title) {
        Task t = new Task(title);
        tasks.add(t);
        repo.save(tasks);
        return t;
    }

    public boolean complete(String id) {
        Optional<Task> found = tasks.stream().filter(t -> t.getId().equals(id)).findFirst();
        if (found.isEmpty()) return false;
        found.get().setDone(true);
        repo.save(tasks);
        return true;
    }

    public boolean delete(String id) {
        boolean removed = tasks.removeIf(t -> t.getId().equals(id));
        if (removed) repo.save(tasks);
        return removed;
    }
}
