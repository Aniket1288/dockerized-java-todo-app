package todolist;

import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {

    static class Task {
        String description;
        boolean isDone;

        Task(String description) {
            this.description = description;
            this.isDone = false;
        }

        @Override
        public String toString() {
            return (isDone ? "[✔] " : "[ ] ") + description;
        }
    }

    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            printMenu();
            choice = getIntInput("Choose an option: ");

            switch (choice) {
                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    markTaskCompleted();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }

        } while (choice != 5);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n== TO-DO LIST MENU ==");
        System.out.println("1. Add a Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Mark Task as Completed");
        System.out.println("4. Delete a Task");
        System.out.println("5. Exit");
    }

    private static void addTask() {
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        tasks.add(new Task(description));

        System.out.println("Task added successfully!");
    }

    private static void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("Your to-do list is empty.");
            return;
        }

        System.out.println("\nYour Tasks:");

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private static void markTaskCompleted() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        viewTasks();

        int index = getIntInput("Enter task number to mark as completed: ") - 1;

        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).isDone = true;
            System.out.println("Task marked as completed.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    private static void deleteTask() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        viewTasks();

        int index = getIntInput("Enter task number to delete: ") - 1;

        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    private static int getIntInput(String message) {

        while (true) {

            System.out.print(message);

            try {

                if (!scanner.hasNextLine()) {
                    System.out.println("\nInput stream closed. Exiting...");
                    System.exit(0);
                }

                String input = scanner.nextLine();

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
