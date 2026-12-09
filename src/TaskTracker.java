import java.util.ArrayList;

public class TaskTracker extends test {
    private final ArrayList<Task> tasks = new ArrayList<>();
    private ProductivityHub hub;

    public TaskTracker(ProductivityHub hub) {
        this.hub = hub;
    }

    public void function() {
        DividerForText();
        System.out.println("What would you like to do?");
        System.out.println("1. Add a task");
        System.out.println("2. View tasks");
        System.out.println("3. Mark a task as done");
        System.out.println("4. Delete a task");
        int choice = readInt();
        switch (choice) {
            case 1:
                addTask();
                function();
                break;
            case 2:
                viewTasks();
                remindUnfinished();
                returnHome();
                break;
            case 3:
                markTaskDone();
                function();
                break;
            case 4:
                deleteTask();
                function();
                break;
            default:
                System.out.println("Invalid choice. Please select a valid option.");
                function();
                break;
        }
    }

    private void addTask() {
        System.out.println("Enter the course code (example: IT101):");
        String course = scanner.nextLine();
        System.out.println("Enter the task:");
        String title = scanner.nextLine();
        System.out.println("Enter the priority (High/Medium/Low) or press Enter for Medium:");
        String priority = scanner.nextLine();
        System.out.println("Enter the deadline (example: Dec 15):");
        String deadline = scanner.nextLine();

        if (priority.isEmpty()) {
            tasks.add(new Task(course, title, deadline));
        } else {
            tasks.add(new Task(course, title, priority, deadline));
        }
        System.out.println("Task added successfully.");
    }

    // method overloading: view ALL tasks...
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("Your tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    // ...or view only the tasks of ONE course (used by the Semestral Overview) bahala ka
    public void viewTasks(String course) {
        boolean found = false;
        for (Task t : tasks) {
            if (t.getCourse().equalsIgnoreCase(course)) {
                System.out.println("   Task: " + t);
                found = true;
            }
        }
        if (!found) {
            System.out.println("   No tasks for this course yet.");
        }
    }

    private void markTaskDone() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        viewTasks();
        System.out.println("Enter the number of the task you finished:");
        int index = readInt() - 1;
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markDone();
            System.out.println("Task marked as done.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    private void deleteTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available to delete.");
            return;
        }
        viewTasks();
        System.out.println("Enter the number of the task you want to delete:");
        int index = readInt() - 1;
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // also called by the main menu, so the user is reminded even after using other features
    public void remindUnfinished() {
        int count = 0;
        for (Task t : tasks) {
            if (!t.isDone()) {
                count++;
            }
        }
        if (count > 0) {
            System.out.println("Reminder: you have " + count + " unfinished task(s).");
        }
    }

    public void returnHome() {
        DividerForText();
        System.out.println("Would you like to return to the main menu? (Y/N)");
        String response = scanner.nextLine();
        if (response.equalsIgnoreCase("Y")) {
            hub.displayOptions();
            int option = readInt();
            hub.executeOption(option);
        } else if (response.equalsIgnoreCase("N")) {
            function();
        } else {
            System.out.println("Please type Y or N.");
            returnHome();
        }
    }
}