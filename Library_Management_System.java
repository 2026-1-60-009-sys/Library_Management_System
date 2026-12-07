
package com.mycompany.library_management_system;


public class Library_Management_System {

 
    public static void main(String[] args) {
        LibraryFileHandler fh = new LibraryFileHandler("library_items.txt");
        LibraryService service = new LibraryService(fh);
        LibraryReciptGenerator receiptGen = new LibraryReciptGenerator();
        LibraryConsoleUI ui = new LibraryConsoleUI(service, receiptGen);

        ui.run();
    }
}