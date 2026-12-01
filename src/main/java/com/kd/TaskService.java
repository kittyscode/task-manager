package com.kd;

import java.util.ArrayList;
import java.util.List;

public class TaskService {

    private final List<Task> tasks = new ArrayList<>();
    private int nextId=1;


    public Task addTask(String title){

        if(title ==null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        Task t=new Task(nextId++,title);
        tasks.add(t);
        return t;
    }

    public List<Task> getAllTasks(){

        return new ArrayList<>(tasks);
        //main can change original list so this new list is a copy of original
        //so original is safe even that copy clear()...
    }


    private Task findById(int id){
        for(Task t:tasks){
            if(t.getId()==id){
                return t;
            }

        }
        return null;
    }
    public boolean markDone(int id){
            Task t=findById(id);
            boolean found=false;

            if(t !=null){
                t.markDone();
                found =true;
            }

            return found;
    }

    public boolean deleteTask(int id){
         Task t=findById(id);
         boolean found=false;
         if(t!=null){
             tasks.remove(t);
             found=true;

         }
         return found;


    }






}
