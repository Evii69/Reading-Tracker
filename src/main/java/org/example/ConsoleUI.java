package org.example;

import java.util.Scanner;

public class ConsoleUI {
    private Scanner scanner = new Scanner(System.in);

    public int getBookNumber(String s) {
        int books = 0;
        while (books < 1) {
            System.out.print(s);
            String input = scanner.nextLine();
            try {
                books = Integer.parseInt(input);
                if (books < 1) {
                    System.out.println("Please enter a positive integer");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
            }
        }
        return books;
    }

    public int getGoal() {
        int goal = getBookNumber("Enter your reading goal: ");
        System.out.println("Your reading goal is " + goal + " books");
        return goal;
    }

    public String getBookTitle() {
        String title = "";
        while (title.isBlank()) {
            System.out.print("Enter book title: ");
            title = scanner.nextLine();
        }
        return title;
    }

    public void printSummary(ReadingTracker tracker) {
        for (int i = 0; i < tracker.getReadBooks(); i++) {
            System.out.println((i + 1) + ". " + tracker.getBooks().get(i).getTitle());
        }

        //Leseziel in Prozent
        System.out.printf("Your Progress is: %.2f%%%n", tracker.getProgress());
        System.out.println("you read " + tracker.getReadBooks() + " from " + tracker.getGoal() + " books this year");
    }

    public void start(ReadingTracker tracker) {
        boolean running = true;
        while (running) {
            System.out.println("Choose a option: ");
            System.out.println("1. Add a book");
            System.out.println("2. Show progress and books");
            System.out.println("3. Exit");
            int choice = getBookNumber("Your choice: ");
            switch (choice) {
                case 1:
                    Book book = new Book(getBookTitle());
                    tracker.addBook(book);
                    break;
                case 2:
                    printSummary(tracker);
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Please choose 1, 2 or 3");

            }
        }
    }


}
