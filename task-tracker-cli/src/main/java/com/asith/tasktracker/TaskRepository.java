package com.asith.tasktracker;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {
    private static final Type LIST_TYPE = new TypeToken<List<Task>>() {}.getType();
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final Path filePath;

    public TaskRepository(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    public List<Task> load() {
        if (!Files.exists(filePath)) return new ArrayList<>();
        try {
            String json = Files.readString(filePath, StandardCharsets.UTF_8);
            List<Task> tasks = gson.fromJson(json, LIST_TYPE);
            return tasks == null ? new ArrayList<>() : tasks;
        } catch (IOException e) {
            System.out.println("Failed to read tasks: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void save(List<Task> tasks) {
        try {
            String json = gson.toJson(tasks, LIST_TYPE);
            Files.writeString(filePath, json, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Failed to save tasks: " + e.getMessage());
        }
    }
}
