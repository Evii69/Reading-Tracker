package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Scanner initialisieren
        Scanner sc = new Scanner(System.in);

        //Readinggoal
        int goal = getGoal(sc);

        ReadingTracker tracker = new ReadingTracker(goal);

        //gelesene Bücher
        int books = getBookNumber("Enter how many books you read: ", sc);

        //Buchtitel von gelesenen Bücher
        String[] booktitles = new String[books];
        for (int i = 0; i < books; i++) {
            String title = "";
            while (title.isBlank()) {
                System.out.print("Enter book title: ");
                title = sc.nextLine();
            }
            booktitles[i] = title;
        }
        for (int i = 0; i < books; i++) {
            System.out.println(i + 1 + ". " + booktitles[i]);
        }

        //Leseziel in Prozent
        System.out.printf("Your Progress is: %.2f%%%n", tracker.getProgress);
        System.out.println("you read " + books + " from " + goal + " books this year");
    }

    private static int getBookNumber(String s, Scanner sc) {
        int books = 0;
        while (books < 1) {
            System.out.print(s);
            String input = sc.nextLine();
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

    private static int getGoal(Scanner sc) {
        int goal = getBookNumber("Enter your reading goal: ", sc);
        System.out.println("Your reading goal is " + goal + " books");
        return goal;
    }
}




