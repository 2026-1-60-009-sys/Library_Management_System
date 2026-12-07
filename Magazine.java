
package com.mycompany.library_management_system;

public class Magazine extends LibraryItem{
   private int issue;

    public Magazine(String id, String title, int issue, boolean avail, String borrower) {
        super(id, title, avail, borrower);
        this.issue = issue;
    }

    public int getIssue() {
        return issue;
    }

    @Override
    public String toFileLine() {
        return "MAGAZINE|" + getId() + "|" + getTitle() + "|" + issue + "|" + isAvail() + "|" + getBorrower();
    }

    @Override
    public void showInfo() {
        System.out.print("[Magazine] ID: " + getId() + " | Title: " + getTitle() + " | Issue: " + issue);
        if (isAvail()) {
            System.out.println(" | Available");
        } else {
            System.out.println(" | Borrowed by " + getBorrower());
        }
    }
}