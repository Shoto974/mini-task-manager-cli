package com.jfa.minitaskmanager;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();
    private int nextId =1;

    public void addTask(String title) {
        tasks.add(new Task(nextId++, title));
        System.out.println("Task added: " + title);
    }

    public void listTasks() {
        if(tasks.isEmpty()){
            System.out.println("No tasks found");
            return;
        }

        System.out.println("Your tasks");
        tasks.forEach(System.out::println);
    }

    public void markTaskAsCompleted(int id) {
        tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .ifPresent(Task::setCompleted);

        System.out.println("Task completed: " + id);
    }

    public void deleteTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
        System.out.println("Task deleted: " + id);
    }

}
