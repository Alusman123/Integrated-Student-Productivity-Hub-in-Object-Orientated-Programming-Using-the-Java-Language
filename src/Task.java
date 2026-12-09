public class Task {
    // encapsulation: private fields, accessed only through methods
    private final String course;
    private final String title;
    private final String priority;
    private final String deadline;
    private boolean done;

    // constructor
    public Task(String course, String title, String priority, String deadline) {
        this.course = course;
        this.title = title;
        this.priority = priority;
        this.deadline = deadline;
        this.done = false;
    }

    // overloaded constructor: no priority given, so it defaults to Medium
    public Task(String course, String title, String deadline) {
        this(course, title, "Medium", deadline);
    }

    public String getCourse() {
        return course;
    }

    public boolean isDone() {
        return done;
    }

    public void markDone() {
        done = true;
    }

    // overriding toString() so a Task prints nicely and whimsically charot
    @Override
    public String toString() {
        String status = done ? "[Done]" : "[Not done]";
        return status + " " + title + " | Course: " + course + " | Priority: " + priority + " | Deadline: " + deadline;
    }
}