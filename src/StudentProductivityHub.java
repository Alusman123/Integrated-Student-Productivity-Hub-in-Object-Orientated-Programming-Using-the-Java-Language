interface StudentProductivityHub {
    // napaka pogi ni dwayne izee
    //ok
    void displayOptions();
    void executeOption(int option);
}

class ProductivityHub implements StudentProductivityHub {
    // one object per feature, created ONCE, so notes and tasks are never lost
    private final NoteTaking notes = new NoteTaking(this);
    private final TaskTracker tracker = new TaskTracker(this);
    private final SemestralOverview overview = new SemestralOverview(this, tracker);

    public void displayOptions() {
        System.out.println("1. Note Taking");
        System.out.println("2. Task Tracker");
        System.out.println("3. Semestral Overview");
        System.out.println("4. Exit");
        tracker.remindUnfinished();
    }

    public void executeOption(int option) {
        switch (option) {
            case 1:
                System.out.println("\nNote Taking has been selected.");
                runFeature(notes);
                break;
            case 2:
                System.out.println("\nTask Tracker has been selected.");
                runFeature(tracker);
                break;
            case 3:
                System.out.println("\nSemestral Overview has been selected.");
                runFeature(overview);
                break;
            case 4:
                System.out.println("(User has chosen to exit the program)");
                System.exit(0);
                break;
            default:
                while (true) {
                    System.out.println("(Please select a valid option)");
                    displayOptions();
                    int newOption = test.readInt();
                    if (newOption >= 1 && newOption <= 4) {
                        executeOption(newOption);
                        break;
                    }
                }
                break;
        }
    }

   
    private void runFeature(test feature) {
        feature.function();
    }
}

   
    private void runFeature(test feature) {
        feature.function();
    }
}
StudentProductivityHub.java
3 KB