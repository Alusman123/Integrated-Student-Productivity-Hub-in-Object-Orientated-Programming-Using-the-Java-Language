import java.util.*;
interface StudentProductivityHub {
    void displayOptions();
    void executeOption(int option);
}
    //WE STILL NEED AN ABSTRACT CLASS FOR THE NOTE TAKING, TASK TRACKER, AND SEMESTRIAL OVERVIEW
abstract class test implements StudentProductivityHub{
    //guys this stuff makes it so the program will stop if the methods aren't implemented yet. edit more stuff hereif you want
}
class ProductivityHub extends test {
    public void displayOptions() {
        System.out.println("1. Note Taking");
        System.out.println("2. Task Tracker");
        System.out.println("3. Semestrial Overview");
        System.out.println("4. Exit");
    }
    public void executeOption(int option) {
        switch (option) {
            case 1:
                System.out.println("Note Taking has been selected.");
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
                    System.out.println("Please select a valid option.");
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
public class App {
    public static void main(String[] args) throws Exception {
        Scanner user_input = new Scanner(System.in);
        System.out.println("Hi and Welcome to the Integrated Student Productivity Hub!");
        System.out.println("Choose between the following options to continue: ");
        ProductivityHub hub = new ProductivityHub();

        int option = user_input.nextInt();
        hub.executeOption(option);
      //HI
      //NAPAKA POGI NI DWAYNE IZEE FERNANDEZ


        // Sir AL's Special Message to the Students
        // * Hello good day po student sorry for being a burden as a teacher i really
        // want all of you to be good if not good knowledgable in programming so i decided
        // to make this to challange you to be better, im very much sorry for this i hope one day 
        // you all understand that im doing this to prepare you for the future <3   *//
    }
}
