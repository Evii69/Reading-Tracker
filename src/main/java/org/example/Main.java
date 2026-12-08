package org.example;


public class Main {
    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI();

        //Readinggoal
        int goal = ui.getGoal();

        ReadingTracker tracker = new ReadingTracker(goal);

        //gelesene Bücher
        int books = ui.getBookNumber("Enter how many books you read: ");

        //Buchtitel von gelesenen Bücher
        for (int i = 0; i < books; i++) {
            Book book = new Book(ui.getBookTitle());
            tracker.addBook(book);
        }
        ui.printSummary(tracker);

    }




}




