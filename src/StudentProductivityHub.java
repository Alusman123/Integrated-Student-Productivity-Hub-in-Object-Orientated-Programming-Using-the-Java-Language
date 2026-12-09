import java.util.Scanner;
interface StudentProductivityHub {
    // napaka pogi ni dwayne izee 
    // add more to interface later for other functions
    void displayOptions();
    void executeOption(int option);
}

class ProductivityHub implements StudentProductivityHub {
    private final NoteTaking notes = new NoteTaking(this);
    private final TaskTracker taskTracker = new TaskTracker(this);
    // add the object the refers to the other classes like the one above 
    //cess for task tracker
    //chad for semestral overview
        public void displayOptions() {
        System.out.println("1. Note Taking");
        System.out.println("2. Task Tracker");
        System.out.println("3. Semestral Overview");
        System.out.println("4. Exit");
    }
    public void executeOption(int option) {
        switch (option) {
            case 1:
                System.out.println("\nNote Taking has been selected.");
                notes.function();
                break;
            case 2:
                System.out.println("\nTask Tracker has been selected.");
                taskTracker.function();
                break;
            case 3:
                System.out.println("\nSemestral Overview has been selected.");
                SemestralOverview overview = new SemestralOverview();
                overview.function();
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