public class Course {
    // static fields: grading info shared by all courses
    static final String DEFAULT_GRADING = "Quizzes 30% | Major Exam 40% | Projects and Activities 30%";
    static final String LAB_GRADING = "Laboratory Activities 40% | Quizzes 20% | Major Exam 40%";

    // encapsulation
    private final String code;
    private final String title;
    private final String intro;
    private final String grading;

    // constructor
    public Course(String code, String title, String intro, String grading) {
        this.code = code;
        this.title = title;
        this.intro = intro;
        this.grading = grading;
    }

    // overloaded constructor: uses the default grading system
    public Course(String code, String title, String intro) {
        this(code, title, intro, DEFAULT_GRADING);
    }

    public String getCode() {
        return code;
    }

    public void displayInfo() {
        System.out.println(code + " - " + title);
        System.out.println("   About: " + intro);
        System.out.println("   Grading system: " + grading);
    }
}