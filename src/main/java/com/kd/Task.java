package com.kd;

import java.time.LocalDate;
import java.util.Optional;

public class Task {

    private int id;
    private String title;
    private Status status;
    private Priority priority;
    private String description;
    private LocalDate dueDate;

    public Task(int id, String title) {
       this(id ,title,Priority.MEDIUM ,null ,null);
    }

    public Task(int id, String title, Priority priority,String description,LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.status = Status.TODO;
        this.priority = priority;
        this.description = description;
        this.dueDate = dueDate;


    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    void markDone(){
        this.status = Status.DONE;
    }


    @Override
    public String toString() {
        return " Task { " + "id= " + id + " | title=" + title + " | status=" + status + '}';
    }

}
