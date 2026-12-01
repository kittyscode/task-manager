package com.kd;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskManagerApp {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskService service = new TaskService();
        while (true) {
            System.out.println("\n1. Add  2. List  3. Done  4. Delete  5. Exit ");

            String input = sc.nextLine();

            switch (input) {
                case "1" -> {
                    System.out.print("Enter title: ");
                    String title = sc.nextLine().trim();
                   try{

                       service.addTask(title);
                       System.out.println("Task Added Successfully.");
                   }
                   catch( IllegalArgumentException e){
                       System.out.println(e.getMessage());
                   }

                }
                case "2" -> {
                   List<Task> list=service.getAllTasks();
                   if(list.isEmpty()){
                       System.out.println("No tasks yet.");
                   }
                   else{
                       for(Task t:list){
                           System.out.println(t);
                       }
                   }
                }
                case "3" -> {
                    System.out.print("Enter Id: ");
                    try {
                        int id = Integer.parseInt(sc.nextLine());
                        if(service.markDone(id)){
                            System.out.println("Task Marked Done Successfully.");
                        }
                        else{
                            System.out.println("No Task Found.");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a number.");
                    }

                }
                case "4" -> {
                    System.out.print("Enter Id: ");
                   try {

                        int id=Integer.parseInt(sc.nextLine());
                       if(service.deleteTask(id)) {
                           System.out.println("Task Deleted Successfully.");

                       }
                       else{
                           System.out.println("No Task Found.");
                       }
                    }
                   catch (NumberFormatException e) {
                       System.out.println("Please enter a number.");
                   }
                }
                case "5" -> {
                    System.out.println("Bye!");
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }




}
