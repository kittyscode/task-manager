package com.kd;

public class Task {

    private final int id;
    private String title;
    private Status status;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
       //here is  status in constructor because always user should start with TODO
        this.status=Status.TODO;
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
