import java.util.Scanner;

abstract class test {
    // static field: ONE Scanner shared by the whole program
    static final Scanner scanner = new Scanner(System.in);

    abstract void function();
    abstract void returnHome();

    static void DividerForText(){
        System.out.println("────────────────────────────────────────────────");
    }

    // static method: reads a whole line and turns it into a number (no leftover newline, no crash on letters)
    static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}