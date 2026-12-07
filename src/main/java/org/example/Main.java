package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Scanner initialisieren
        Scanner sc = new Scanner(System.in);

        //Readinggoal
        int goal = 0;
        while (goal < 1) {
            System.out.print("Enter your reading goal: ");
            String input = sc.nextLine();
            try {
                goal = Integer.parseInt(input);
                if (goal < 1) {
                    System.out.println("Please enter a positive integer");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
            }
        }
        System.out.println("Your reading goal is " + goal + " books");

        //gelesene Bücher
        int books = 0;
        while (books < 1) {
            System.out.print("Enter how many books you read: ");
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
        double percent = (books / (double) goal) * 100;
        System.out.printf("Your Progress is: %.2f%%%n", percent);
        System.out.println("you read " + books + " from " + goal + " books this year");
    }
}




