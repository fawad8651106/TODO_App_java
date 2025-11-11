package todoapp.model;

import java.io.Serializable;

public class Task implements Serializable {
    private String title;
    private String description;
    private String category;
    private String date;
    private String status;
    private String priority;

    public Task(String title, String description, String category, String date, String status, String priority) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.date = date;
        this.status = status;
        this.priority = priority;
    }

    // Getters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
    public String getStatus() { return status; }
    public String getPriority() { return priority; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setCategory(String category) { this.category = category; }
    public void setDate(String date) { this.date = date; }
    public void setStatus(String status) { this.status = status; }
    public void setPriority(String priority) { this.priority = priority; }
}
