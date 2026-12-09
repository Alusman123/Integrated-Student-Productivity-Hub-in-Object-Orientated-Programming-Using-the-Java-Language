import java.util.ArrayList;
import java.util.List;

public class NoteTaking extends test {
    private final List<String> notes = new ArrayList<>();
    private ProductivityHub hub;

    public NoteTaking(ProductivityHub hub) {
        this.hub = hub;
    }
    void function() {
        DividerForText();
        System.out.println("Would you like to create a new note, view existing notes, or delete a note?");
        System.out.println("1. Create a new note");
        System.out.println("2. View existing notes");
        System.out.println("3. Delete a note");
        int choice = readInt();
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
            case 3:
                if (notes.isEmpty()) {
                    System.out.println("No notes available to delete.");
                    function();
                } else {
                    System.out.println("Existing notes:");
                    for (int i = 0; i < notes.size(); i++) {
                        System.out.println((i + 1) + ". " + notes.get(i));
                    }
                    System.out.println("Enter the number of the note you want to delete:");
                    int noteIndex = readInt() - 1;
                    if (noteIndex >= 0 && noteIndex < notes.size()) {
                        notes.remove(noteIndex);
                        System.out.println("Note deleted successfully.");
                        function();
                    } else {
                        System.out.println("Invalid note number.");
                        function();
                    }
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
