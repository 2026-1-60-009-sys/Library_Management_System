
package com.mycompany.library_management_system;
import java.util.ArrayList;
import java.util.Scanner;

public class LibraryConsoleUI {
    private LibraryService service;
    private LibraryReciptGenerator receiptGen;
    private Scanner sc;

    public LibraryConsoleUI(LibraryService service, LibraryReciptGenerator receiptGen) {
        this.service = service;
        this.receiptGen = receiptGen;
        this.sc = new Scanner(System.in);
    }

    public void run() {
        service.load();

        for (int i = 0; i < 1000; i++) {
            showMenu();
            System.out.print("Choice: ");
            String ch = sc.nextLine().trim();

            if (ch.equals("1")) {
                addBook();
            } else if (ch.equals("2")) {
                addMagazine();
            } else if (ch.equals("3")) {
                showAll();
            } else if (ch.equals("4")) {
                searchTitle();
            } else if (ch.equals("5")) {
                doBorrow();
            } else if (ch.equals("6")) {
                doReturn();
            } else if (ch.equals("7")) {
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Wrong choice.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n1. Add Book");
        System.out.println("2. Add Magazine");
        System.out.println("3. View All");
        System.out.println("4. Search Title");
        System.out.println("5. Borrow");
        System.out.println("6. Return");
        System.out.println("7. Exit");
    }

    private void addBook() {
        System.out.print("ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Title: ");
        String title = sc.nextLine().trim();
        System.out.print("Pages: ");
        String pText = sc.nextLine().trim();

        int pages = 0;
        try {
            pages = Integer.parseInt(pText);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }

        Book b = new Book(id, title, pages, true, "NONE");
        if (service.addItem(b)) {
            System.out.println("Book added.");
        } else {
            System.out.println("Failed (maybe duplicate ID).");
        }
    }

    private void addMagazine() {
        System.out.print("ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Title: ");
        String title = sc.nextLine().trim();
        System.out.print("Issue: ");
        String isText = sc.nextLine().trim();

        int issue = 0;
        try {
            issue = Integer.parseInt(isText);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }

        Magazine m = new Magazine(id, title, issue, true, "NONE");
        if (service.addItem(m)) {
            System.out.println("Magazine added.");
        } else {
            System.out.println("Failed (maybe duplicate ID).");
        }
    }

    private void showAll() {
        ArrayList<LibraryItem> list = service.getItems();
        if (list.isEmpty()) {
            System.out.println("No items.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            list.get(i).showInfo();
        }
    }

    private void searchTitle() {
        System.out.print("Keyword: ");
        String key = sc.nextLine().trim();
        ArrayList<LibraryItem> res = service.findByTitle(key);
        if (res.isEmpty()) {
            System.out.println("Nothing found.");
            return;
        }
        for (int i = 0; i < res.size(); i++) {
            res.get(i).showInfo();
        }
    }

    private void doBorrow() {
        System.out.print("Item ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Borrower Name: ");
        String name = sc.nextLine().trim();

        try {
            service.borrowItem(id, name);
            LibraryItem item = service.findById(id);
            if (item != null) {
                String r = receiptGen.makeBorrowReceipt(item, name);
                receiptGen.saveReceipt(r);
            }
        } catch (ItemNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void doReturn() {
        System.out.print("Item ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Late days: ");
        String dText = sc.nextLine().trim();

        int days = 0;
        try {
            days = Integer.parseInt(dText);
        } catch (NumberFormatException e) {
            System.out.println("Invalid days.");
            return;
        }

        try {
            LibraryItem item = service.findById(id);
            double fee = service.returnItem(id, days);
            if (item != null) {
                String r = receiptGen.makeReturnReceipt(item, days, fee);
                receiptGen.saveReceipt(r);
            }
        } catch (ItemNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}