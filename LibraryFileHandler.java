
package com.mycompany.library_management_system;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class LibraryFileHandler {
    private String path;

    public LibraryFileHandler(String path) {
        this.path = path;
    }

    public ArrayList<LibraryItem> loadData() {
        ArrayList<LibraryItem> list = new ArrayList<>();
        File f = new File(path);
        if (!f.exists()) {
            return list;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(f));
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.equals("")) {
                    continue;
                }
                String[] p = line.split("\\|");
                if (p.length < 6) {
                    continue;
                }

                String kind = p[0].trim();
                String id = p[1].trim();
                String title = p[2].trim();
                int num = Integer.parseInt(p[3].trim());
                boolean avail = Boolean.parseBoolean(p[4].trim());
                String borrower = p[5].trim();

                if (kind.equals("BOOK")) {
                    list.add(new Book(id, title, num, avail, borrower));
                } else if (kind.equals("MAGAZINE")) {
                    list.add(new Magazine(id, title, num, avail, borrower));
                }
            }
            br.close();
        } catch (IOException | NumberFormatException e) {
            System.out.println("Load error: " + e.getMessage());
        }
        return list;
    }

    public void saveData(ArrayList<LibraryItem> list) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(path));
            for (int i = 0; i < list.size(); i++) {
                bw.write(list.get(i).toFileLine());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }
}