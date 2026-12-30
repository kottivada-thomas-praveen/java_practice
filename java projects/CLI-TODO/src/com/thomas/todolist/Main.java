package com.thomas.todolist;

//1. Empty title and description validation.
//        2. Negative ID validation.
//        3. Handling non-numeric input.
//        4. Preventing completion of an already completed task.
//        5. Updating an existing task.

import model.Task;
import model.TaskStatus;
import service.TaskManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TaskManager tm = new TaskManager();
        int userInput;
        do {
            System.out.println("========== TODO LIST ==========");
            System.out.println("1. Add Task");
            System.out.println("2. Display All Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Search Task");
            System.out.println("5. Complete Task");
            System.out.println("6. Exit");
            System.out.println("================================");
            System.out.println("Enter your choice:");
            userInput = input.nextInt();

            switch (userInput){
                case 1:
                    System.out.println("Enter the ID :");
                    int id = input.nextInt();
                    input.nextLine();
                    System.out.println("Enter the Title :");
                    String title = input.nextLine();
                    System.out.println("Enter the description :");
                    String description = input.nextLine();
                    TaskStatus status = TaskStatus.PENDING;

                    Task t1 = new Task(id,title,description,status);
                    tm.addTask(t1);
                    break;
                case 2:
                    //Display all tasks
                    tm.displayTasks();
                    break;
                case 3:
                    //delete task
                    System.out.println("Enter the Task ID :");
                    int taskid = input.nextInt();
                    tm.deleteTask(taskid);
                    break;
                case 4:
                    //search task
                    System.out.println("Enter the Task ID :");
                    int Staskid = input.nextInt();
                    tm.searchTask(Staskid);
                    break;
                case 5:
                    //complete Task
                    System.out.println("Enter the Task ID :");
                    int Ctaskid = input.nextInt();
                    tm.completeTask(Ctaskid);
                    break;
                case 6:
                    //Exit
                    System.out.println("Thank you for using Todo list");
                    break;
                default:
                    System.err.println("INVALID INPUT!!!! choice between 1 to 6");
            }
        }
        while (userInput!=6);
    }

}