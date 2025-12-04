import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {
    private static ArrayList<String> tasks = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";

    public static void main(String[] args) {
        while (true) {
            displayMenu();

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTask();
                    break;
                case 3:
                    markTaskCompleted();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    System.err.println("Exiting....Goodbye and Tata....");
                    break;
                default:
                    System.err.println("Invalid choice!.Please try again Later..");

            }
        }
    }

    public static void displayMenu() {
        System.err.println("\n--**---To-Do List Menu---**--");
        System.err.println("1.Add a task");
        System.err.println("2.View All Task");
        System.err.println("3.Mark a task is completed");
        System.err.println("4.Delete a task");
        System.err.println("5.Exit");
        System.err.println("Enter Your Choice : ");
    }

    public static void addTask() {
        System.err.print("Enter your task: ");
        String task = sc.nextLine();
        tasks.add(task);
        System.err.println(" YOUR TASK IS ADDED ");
    }

    public static void viewTask() {
        if (tasks.isEmpty()) {
            System.out.println(RED + "No task available! Add your task." + RESET);
            return;
        }
        System.err.println("\n-----Your Task-----");
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).contains("[completed]")) {
                System.out.println((i + 1) + ". " + GREEN + tasks.get(i) + RESET);
            } 
            else {
                System.out.println((i + 1) + ". " + RED + tasks.get(i) + RESET);
            }
        }
    }

    public static void markTaskCompleted() {
        if (tasks.isEmpty()) {
            System.err.println("No task avaliable");
            return;
        }

        viewTask();
        System.out.print("Enter the task number to mark as complete : ");
        int taskNumber = sc.nextInt();
        sc.nextLine();

        if (taskNumber <= 0 || taskNumber > tasks.size()) {
            System.err.println("Invalid! task Number");
        }

        else {
            String taskComplted = tasks.get(taskNumber - 1) + " [completed] ";
            tasks.set(taskNumber - 1, taskComplted);
            System.out.println(GREEN + "Task masked as complete!" + RESET);
        }
    }

    public static void deleteTask() {
        if (tasks.isEmpty()) {
            System.err.println("No any task is avaliable. Add your task!");
            return;
        }

        viewTask();
        System.out.print("Enter the task number that you want to remove : ");
        int taskNumber = sc.nextInt();
        sc.nextLine();

        if (taskNumber <= 0 || taskNumber > tasks.size()) {
            System.err.println("Invalid Number!");
            return;
        }

        else {
            tasks.remove(taskNumber - 1);
            System.out.println("Task remove successfully");
            return;
        }
    }
}
