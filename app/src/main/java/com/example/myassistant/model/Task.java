package com.example.myassistant.model;

import com.google.gson.annotations.SerializedName;

public class Task {

    private int id;
    private String date;
    private String time;
    private String details;
    private String priority;
    private String remarks;
    private String status_name;
    private String category_name;

    @SerializedName("task_categories_id")
    private String taskCategoriesId; // nullable

    @SerializedName("created_by")
    private String createdBy;

    // Constructor
    public Task(int id, String date, String time, String details, String priority, String status_name,
                String taskCategoriesId, String remarks, String createdBy, String category) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.details = details;
        this.priority = priority;
        this.status_name = status_name;
        this.taskCategoriesId = taskCategoriesId;
        this.remarks = remarks;
        this.createdBy = createdBy;
        this.category_name = category;
    }

    // Getters
    public int getId() { return id; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getDetails() { return details; }
    public String getPriority() { return priority; }
    public String getStatus() { return status_name; }
    public String getTaskCategoriesId() { return taskCategoriesId; }
    public String getRemarks() { return remarks; }
    public String getCreatedBy() { return createdBy; }
    public String getCategoryName() { return category_name; }
}
