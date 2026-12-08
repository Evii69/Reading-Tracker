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

}
