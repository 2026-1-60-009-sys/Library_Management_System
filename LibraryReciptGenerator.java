
package com.mycompany.library_management_system;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class LibraryReciptGenerator {

    private String fileName;

    public LibraryReciptGenerator() {
        this.fileName = "receipts.txt";
    }

    public String makeBorrowReceipt(LibraryItem item, String borrower) {
        String text = "";
        text += "=== BORROW RECEIPT ===\n";
        text += "ID: " + item.getId() + "\n";
        text += "Title: " + item.getTitle() + "\n";
        text += "Borrower: " + borrower + "\n";
        text += "======================\n";
        return text;
    }

    public String makeReturnReceipt(LibraryItem item, int days, double fee) {
        String text = "";
        text += "=== RETURN RECEIPT ===\n";
        text += "ID: " + item.getId() + "\n";
        text += "Title: " + item.getTitle() + "\n";
        text += "Late Days: " + days + "\n";
        text += "Fee: " + fee + "\n";
        text += "======================\n";
        return text;
    }

    public void saveReceipt(String text) {
        System.out.println(text);
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true));
            bw.write(text);
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Receipt save error: " + e.getMessage());
        }
    }
}