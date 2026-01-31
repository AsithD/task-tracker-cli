package com.asith.tasktracker;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        TaskService service = new TaskService(new TaskRepository("tasks.json"));
        Scanner sc = new Scanner(System.in);

        System.out.println("TaskTracker CLI");
        System.out.println("Commands: add <title> | list | done <id> | del <id> | help | exit");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] parts = input.split("\\s+", 2);
            String cmd = parts[0].toLowerCase();
            String rest = parts.length > 1 ? parts[1].trim() : "";

            switch (cmd) {
                case "add" -> {
                    if (rest.isEmpty()) {
                        System.out.println("Usage: add <title>");
                        break;
                    }
                    Task t = service.add(rest);
                    System.out.println("Added: " + t.getTitle() + " (id: " + t.getId() + ")");
                }
                case "list" -> printTasks(service.list());
                case "done" -> {
                    if (rest.isEmpty()) { System.out.println("Usage: done <id>"); break; }
                    System.out.println(service.complete(rest) ? "Marked done." : "Task not found.");
                }
                case "del" -> {
                    if (rest.isEmpty()) { System.out.println("Usage: del <id>"); break; }
                    System.out.println(service.delete(rest) ? "Deleted." : "Task not found.");
                }
                case "help" -> System.out.println("Commands: add <title> | list | done <id> | del <id> | help | exit");
                case "exit" -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Unknown command. Type: help");
            }
        }
    }

    private static void printTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("(no tasks)");
            return;
        }
        for (Task t : tasks) {
            String status = t.isDone() ? "[x]" : "[ ]";
            System.out.println(status + " " + t.getTitle() + "  (id: " + t.getId() + ")");
        }
    }
}
