import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NoteTaking extends test {
    private final Scanner scanner = new Scanner(System.in);
    List<String> notes = new ArrayList<>();

    void function() {
        DividerForText();
        System.out.println("Would you like to create a new note or view existing notes?");
        System.out.println("1. Create a new note");
        System.out.println("2. View existing notes");
        int choice = scanner.nextInt();
        scanner.nextLine(); 
        switch (choice) {
            case 1:
                System.out.println("Enter your note:");
                notes.add(scanner.nextLine());
                System.out.println("Note created successfully.");
                function(); 
                break;
            case 2:
                if (notes.isEmpty()) {
                    System.out.println("No notes available.");
                    function();
                } else {
                    System.out.println("Existing notes:");
                      for (String savedNote : notes) {
                        System.out.println("- " + savedNote);
                }
                returnHome();
            }             
                break;
            default:
                System.out.println("Invalid choice. Please select a valid option.");
                function(); 
                break;
        }
    }
    void returnHome() {
        DividerForText();
        System.out.println("Would you like to return to the main menu? (Y/N)");
        String response = scanner.nextLine();
        if (response.equalsIgnoreCase("Y")) {
            StudentProductivityHub hub = new ProductivityHub();
            hub.displayOptions();
            int option = scanner.nextInt();
            hub.executeOption(option);
        } else if (response.equalsIgnoreCase("N")) {
            function();
        }
    }
}