package todoapp.controller;

import todoapp.model.Task;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class TaskManager {
    private final List<Task> tasks;
    private final List<String> categories;
    private static final String DATA_FILE = "data/tasks.dat";

    public TaskManager() {
        tasks = new ArrayList<>();
        categories = new ArrayList<>(Arrays.asList("General", "Work", "Personal"));
        loadTasks();
    }

    public List<Task> getTasks() { return tasks; }

    public void addTask(Task task) {
        tasks.add(task);
        sortTasks();
        saveTasks();
    }

    public void removeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            saveTasks();
        }
    }

    public void markTaskDone(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).setStatus("Completed");
            sortTasks();
            saveTasks();
        }
    }

    public void updateTask(int index, Task updatedTask) {
        if (index >= 0 && index < tasks.size()) {
            tasks.set(index, updatedTask);
            sortTasks();
            saveTasks();
        }
    }

    public List<String> getCategories() { return categories; }

    public void addCategory(String category) {
        if (!categories.contains(category)) categories.add(category);
    }

    private void sortTasks() {
        tasks.sort(Comparator
                .comparing(Task::getCategory)
                .thenComparing((Task t) -> switch (t.getPriority()) {
                    case "High" -> 1;
                    case "Medium" -> 2;
                    case "Low" -> 3;
                    default -> 4;
                }));
    }

    // Search by title
    public List<Task> searchTasks(String query) {
        if (query == null || query.trim().isEmpty()) return new ArrayList<>(tasks);
        String lower = query.toLowerCase();
        return tasks.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    // Save tasks to file
    public void saveTasks() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            out.writeObject(tasks);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load tasks from file
    @SuppressWarnings("unchecked")
    public void loadTasks() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            List<Task> loadedTasks = (List<Task>) in.readObject();
            tasks.addAll(loadedTasks);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
