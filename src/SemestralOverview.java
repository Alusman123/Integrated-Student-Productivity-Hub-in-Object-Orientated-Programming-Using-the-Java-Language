import java.util.ArrayList;

public class SemestralOverview extends test {
    private final ArrayList<Course> courses = new ArrayList<>();
    private ProductivityHub hub;
    private TaskTracker tracker;

    public SemestralOverview(ProductivityHub hub, TaskTracker tracker) {
        this.hub = hub;
        this.tracker = tracker;
    }

    public void function() {
        DividerForText();
        System.out.println("Select your course:");
        System.out.println("1. BSIT");
        System.out.println("2. BSCS");
        int program = readInt();
        System.out.println("Enter your year level (1 or 2):");
        int year = readInt();

        loadCourses(program, year);

        if (courses.isEmpty()) {
            System.out.println("No courses available for that course and year level yet.");
        } else {
            System.out.println("\nHere are the courses you need to take this semester:\n");
            for (Course c : courses) {
                c.displayInfo();
                tracker.viewTasks(c.getCode());   // data from the Task Tracker here
                System.out.println();
            }
            tracker.remindUnfinished();
        }
        returnHome();
    }

    // sample curriculum: 
    private void loadCourses(int program, int year) {
        courses.clear();
        if (program == 1 && year == 1) {
            courses.add(new Course("IT101", "Introduction to Computing",
                    "Basics of computers, hardware, software, and how technology is used every day."));
            courses.add(new Course("IT102", "Computer Programming 1",
                    "Programming fundamentals: variables, conditions, loops, and simple methods.", Course.LAB_GRADING));
            courses.add(new Course("GE101", "Understanding the Self",
                    "Explores how the self is shaped by family, society, and culture."));
        } else if (program == 1 && year == 2) {
            courses.add(new Course("IT201", "Object-Oriented Programming",
                    "Classes, objects, inheritance, interfaces, and polymorphism in Java.", Course.LAB_GRADING));
            courses.add(new Course("IT202", "Data Structures and Algorithms",
                    "Organizing and processing data using lists, stacks, queues, and sorting.", Course.LAB_GRADING));
            courses.add(new Course("IT203", "Database Management Systems",
                    "Designing databases and writing basic SQL queries."));
        } else if (program == 2 && year == 1) {
            courses.add(new Course("CS101", "Introduction to Computer Science",
                    "Overview of computing, problem solving, and how programs work."));
            courses.add(new Course("CS102", "Programming Fundamentals",
                    "Writing basic programs using variables, decisions, loops, and methods.", Course.LAB_GRADING));
            courses.add(new Course("MATH101", "Discrete Mathematics",
                    "Logic, sets, and counting, which are the math foundations of computing.",
                    "Quizzes 30% | Major Exams 50% | Seatwork 20%"));
        } else if (program == 2 && year == 2) {
            courses.add(new Course("CS201", "Object-Oriented Programming",
                    "Classes, objects, inheritance, interfaces, and polymorphism in Java.", Course.LAB_GRADING));
            courses.add(new Course("CS202", "Data Structures and Algorithms",
                    "Organizing and processing data using lists, stacks, queues, and sorting.", Course.LAB_GRADING));
            courses.add(new Course("CS203", "Computer Organization",
                    "How a computer works inside: processors, memory, and number systems."));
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