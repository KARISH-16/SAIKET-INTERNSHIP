package Internship;
import java.util.Scanner;
public class ToDoListBasic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] tasks = new String[50];
        boolean[] done = new boolean[50];
        int total = 0;
        int choice;

        while (true) {
            System.out.println("\n--- TO DO LIST ---");
            System.out.println("1. Add Task");
            System.out.println("2. Mark Task as Done");
            System.out.println("3. View Tasks");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter task: ");
                String t = sc.nextLine();
                tasks[total] = t;
                done[total] = false;
                total++;
                System.out.println("Task added!");

            } else if (choice == 2) {
                System.out.print("Enter task number: ");
                int n = sc.nextInt();
                if (n > 0 && n <= total) {
                    done[n - 1] = true;
                    System.out.println("Task marked as done!");
                } else {
                    System.out.println("Invalid task number!");
                }

            } else if (choice == 3) {
                System.out.println("\nYour Tasks:");
                if (total == 0) {
                    System.out.println("No tasks added yet!");
                } else {
                    for (int i = 0; i < total; i++) {
                        if (done[i])
                            System.out.println((i + 1) + ". " + tasks[i] + " - Done");
                        else
                            System.out.println((i + 1) + ". " + tasks[i] + " - Pending");
                    }
                }

            } else if (choice == 4) {
                System.out.println("Exiting program...");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
