package service;

import model.Task;
import model.TaskStatus;

import java.util.ArrayList;

//@SuppressWarnings()
public class TaskManager {
    private final ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(Task task){
        if (task != null){
            for(int i = 0; i < tasks.size(); i++) {
                Task t = tasks.get(i);
                if (task.getId()==t.getId()){
                    System.out.println("Task id already exists.......\ntry with different Task ID");
                    return;
                }
            }
            tasks.add(task);
        }
    }

    public void displayTasks(){
        if (tasks.isEmpty()){
            System.out.println("No tasks available");
        }
        else {
            for (Task t : tasks){
                System.out.println("--------------------");
                System.out.println("ID          : " + t.getId());
                System.out.println("Title       : " + t.getTitle());
                System.out.println("Description : " + t.getDescription());
                System.out.println("Status      : " + t.getStatus());
//                System.out.println("ID : "+t.getId() + "\nTitla : "+t.getTitle() + "\nDecription : "+t.getDescription()+"\nStatus : "+t.getStatus());
            }
        }
    }

    //understand this
    public void deleteTask(int id){
        for (int i=0;i < tasks.size();i++){
            Task t = tasks.get(i);
            if (id == t.getId()){
                tasks.remove(i);
                System.out.println("Task removed Successfully");
                return;
            }
        }
            System.out.println("Task not found");
    }

    public void searchTask(int id){
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            if (id == t.getId()) {
                System.out.println("--------------------");
                System.out.println("ID          : " + t.getId());
                System.out.println("Title       : " + t.getTitle());
                System.out.println("Description : " + t.getDescription());
                System.out.println("Status      : " + t.getStatus());
                return;
            }
        }
            System.out.println("Task Not Found");
    }

    public void completeTask(int id){
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            if (id == t.getId()){
                t.setStatus(TaskStatus.COMPLETED);
                System.out.println("Task completed successfully");
                return;
            }
        }
            System.out.println("Task Not Found");
    }
}
