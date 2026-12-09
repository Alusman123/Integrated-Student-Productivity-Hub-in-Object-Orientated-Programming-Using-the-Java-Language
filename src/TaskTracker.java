import java.util.Scanner;

public class TaskTracker extends test {
    private final Scanner scanner = new Scanner(System.in);
    private final ProductivityHub hub;
    private final String[] tasks = new String[50];
    private final String[] taskStatus = new String[50];
    private int taskCount = 0;

    public TaskTracker(ProductivityHub hub) {
        this.hub = hub;
    }

    @Override
    public void function() {
        DividerForText();
        remindUnfinishedTasks();

        System.out.println("1. Add a task");
        System.out.println("2. View tasks");
        System.out.println("3. Delete a task");
        System.out.println("4. Return to main menu");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            addTask();
            function();
        } else if (choice == 2) {
            viewTasks();
            returnHome();
        } else if (choice == 3) {
            deleteTask();
            function();
        } else if (choice == 4) {
            returnHome();
        } else {
            System.out.println("Invalid choice. Please try again.");
            function();
        }
    }

    public void addTask() {
        if (taskCount >= 50) {
            System.out.println("Task list is full.");
            return;
        }

        System.out.print("Enter course: ");
        String course = scanner.nextLine();

        System.out.print("Enter priority (High / Medium / Low): ");
        String priority = scanner.nextLine();

        System.out.print("Enter deadline: ");
        String deadline = scanner.nextLine();

        tasks[taskCount] = "[" + course + "] Priority: " + priority + " | Deadline: " + deadline;
        taskStatus[taskCount] = "Not Done";
        taskCount++;

        System.out.println("Task added!");
    }

    public void viewTasks() {
        if (taskCount == 0) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n--- Task List ---");
        for (int i = 0; i < taskCount; i++) {
            System.out.println((i + 1) + ". " + tasks[i] + " [" + taskStatus[i] + "]");
        }

        System.out.print("Mark a task as Done? Enter task number (or 0 to skip): ");
        int num = scanner.nextInt();
        scanner.nextLine();

        if (num >= 1 && num <= taskCount) {
            taskStatus[num - 1] = "Done";
            System.out.println("Task marked as Done!");
        }
    }

    public void deleteTask() {
        if (taskCount == 0) {
            System.out.println("No tasks to delete.");
            return;
        }

        System.out.println("\n--- Task List ---");
        for (int i = 0; i < taskCount; i++) {
            System.out.println((i + 1) + ". " + tasks[i] + " [" + taskStatus[i] + "]");
        }

        System.out.print("Enter task number to delete: ");
        int del = scanner.nextInt();
        scanner.nextLine();

        if (del >= 1 && del <= taskCount) {
            // Shift items left so there is no empty gap in the array
            for (int i = del - 1; i < taskCount - 1; i++) {
                tasks[i] = tasks[i + 1];
                taskStatus[i] = taskStatus[i + 1];
            }
            tasks[taskCount - 1] = null;
            taskStatus[taskCount - 1] = null;
            taskCount--;
            System.out.println("Task deleted!");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // Reminds the user only when returning to TaskTracker if unfinished tasks exist
    private void remindUnfinishedTasks() {
        boolean hasUnfinished = false;

        for (int i = 0; i < taskCount; i++) {
            if (taskStatus[i].equals("Not Done")) {
                if (!hasUnfinished) {
                    System.out.println("Reminder - Unfinished Tasks:");
                    hasUnfinished = true;
                }
                System.out.println("- " + tasks[i]);
            }
        }
    }

    @Override
    public void returnHome() {
        DividerForText();
        System.out.print("Would you like to return to the main menu? (Y/N): ");
        String response = scanner.nextLine();

        if (response.equalsIgnoreCase("Y")) {
            hub.displayOptions();
            int option = scanner.nextInt();
            scanner.nextLine();
            hub.executeOption(option);
        } else if (response.equalsIgnoreCase("N")) {
            function();
        } else {
            System.out.println("Please type Y or N.");
            returnHome();
        }
    }
}
