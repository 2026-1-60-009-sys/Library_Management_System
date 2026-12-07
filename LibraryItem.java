
package com.mycompany.library_management_system;


public abstract class LibraryItem {
   private String id;
    private String title;
    private boolean avail;
    private String borrower;

    public LibraryItem(String id, String title, boolean avail, String borrower) {
        this.id = id;
        this.title = title;
        this.avail = avail;
        if (borrower == null || borrower.trim().equals("")) {
            this.borrower = "NONE";
        } else {
            this.borrower = borrower.trim();
        }
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvail() {
        return avail;
    }

    public void setAvail(boolean avail) {
        this.avail = avail;
    }

    public String getBorrower() {
        return borrower;
    }

    public void setBorrower(String borrower) {
        if (borrower == null || borrower.trim().equals("")) {
            this.borrower = "NONE";
        } else {
            this.borrower = borrower.trim();
        }
    }

    public abstract String toFileLine();

    public void showInfo() {
        System.out.print("ID: " + id + " | Title: " + title);
        if (avail) {
            System.out.println(" | Available");
        } else {
            System.out.println(" | Borrowed by " + borrower);
        }
    }}