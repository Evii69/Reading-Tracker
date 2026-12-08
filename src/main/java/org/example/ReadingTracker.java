package org.example;

import java.util.ArrayList;

public class ReadingTracker {
    private ArrayList<Book> books = new ArrayList<>();
    private int goal;

    public void addBook(Book book) {
        books.add(book);
    }

    public ReadingTracker(int goal) {
        this.goal = goal;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public double getProgress() {
        return (books.size() / (double) goal) * 100;
    }

    public int getReadBooks() {
        return books.size();
    }

    public int getGoal() {
        return goal;
    }

}
