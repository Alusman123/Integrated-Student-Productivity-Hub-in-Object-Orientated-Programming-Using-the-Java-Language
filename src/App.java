import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner user_input = new Scanner(System.in);
        System.out.println("Welcome to the Integrated Student Productivity Hub!");
        System.out.println("Please input your name and course.");
        String name = user_input.nextLine();
        String course = user_input.nextLine();
        System.out.println("Hello " + name + " from " + course + "!");
        
        System.out.println("Choose between the following options to continue: ");
        ProductivityHub hub = new ProductivityHub();
        hub.displayOptions();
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
