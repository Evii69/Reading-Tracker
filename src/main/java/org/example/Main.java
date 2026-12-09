package org.example;


public class Main {
    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI();
        BookStorage bookStorage = new BookStorage();

        ReadingTracker tracker = bookStorage.load();
        if (tracker == null) {
            int goal = ui.getGoal();
            tracker = new ReadingTracker(goal);
        } else {
            ui.printSummary(tracker);
        }
        ui.start(tracker);
        bookStorage.save(tracker);

    }
}




