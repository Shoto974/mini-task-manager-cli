package com.jfa.minitaskmanager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var taskManager = new TaskManager();
        var running = true;

        System.out.println("Welcome to Task Manager!");

        while (running) {
            System.out.println("""
                    Choose an option:
                    1. Add a task
                    2. List a task
                    3. Mark a task as completed
                    4. Delete a task
                    5. Exit
                    """);

            System.out.println("Your choice: ");
            var choice = scanner.nextLine();

            switch (choice) {
                case "1" ->{
                    System.out.println("Enter the name of the task: ");
                    taskManager.addTask(scanner.nextLine());
                }
                case "2" -> taskManager.listTasks();

                case "3" ->{
                    System.out.println("Enter the task ID: ");
                    taskManager.markTaskAsCompleted(Integer.parseInt(scanner.nextLine()));
                }

                case "4" ->{
                    System.out.println("Enter the task ID: ");
                    taskManager.deleteTask(Integer.parseInt(scanner.nextLine()));
                }
                case "5" ->{
                    System.out.println("Bye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice");
            }
        }
        scanner.close();
    }
}