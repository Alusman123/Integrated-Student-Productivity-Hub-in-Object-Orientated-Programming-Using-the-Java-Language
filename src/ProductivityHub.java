import java.util.*;

class ProductivityHub implements StudentProductivityHub {
    public void displayOptions() {
        System.out.println("1. Note Taking");
        System.out.println("2. Task Tracker");
        System.out.println("3. Semestrial Overview");
        System.out.println("4. Exit");
    }
    public void executeOption(int option) {
        switch (option) {
            case 1:
                NoteTaking notes = new NoteTaking();
                notes.functionNote();
                break;
            case 2:
                System.out.println("Task Tracker has beenselected.");   
                break;
            case 3:
                System.out.println("Semestrial Overview has been selected.");
                break;
            case 4: 
                System.out.println("(User has chosen to exit the program)");
                System.exit(0);
                break;
            default:
                while (true) {
                    System.out.println("(Please select a valid option)");
                    Scanner new_input = new Scanner(System.in);
                    int newOption = new_input.nextInt();
                    if (newOption >= 1 && newOption <= 4) {
                        executeOption(newOption);
                        break;
                    }
                }
                break;
        }
    }
}