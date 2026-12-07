
package com.mycompany.library_management_system;

public class Book extends LibraryItem{
    private int pages;

    public Book(String id, String title, int pages, boolean avail, String borrower) {
        super(id, title, avail, borrower);
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toFileLine() {
        return "BOOK|" + getId() + "|" + getTitle() + "|" + pages + "|" + isAvail() + "|" + getBorrower();
    }

    @Override
    public void showInfo() {
        System.out.print("[Book] ID: " + getId() + " | Title: " + getTitle() + " | Pages: " + pages);
        if (isAvail()) {
            System.out.println(" | Available");
        } else {
            System.out.println(" | Borrowed by " + getBorrower());
        }
    }
}