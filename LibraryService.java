package com.mycompany.library_management_system;
import java.util.ArrayList;

public class LibraryService {
    private ArrayList<LibraryItem> items;
    private LibraryFileHandler fileHandler;
    private LateFeeCalculator feeCalc;

    public LibraryService(LibraryFileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.feeCalc = new LateFeeCalculator();
        this.items = new ArrayList<>();
    }

    public void load() {
        items = fileHandler.loadData();
    }

    public ArrayList<LibraryItem> getItems() {
        return items;
    }

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            return false;
        }
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId().equalsIgnoreCase(item.getId())) {
                return false;
            }
        }
        items.add(item);
        fileHandler.saveData(items);
        return true;
    }

    public LibraryItem findById(String id) {
        if (id == null) {
            return null;
        }
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId().equalsIgnoreCase(id.trim())) {
                return items.get(i);
            }
        }
        return null;
    }

    public ArrayList<LibraryItem> findByTitle(String key) {
        ArrayList<LibraryItem> found = new ArrayList<>();
        if (key == null) {
            return found;
        }
        String k = key.trim().toLowerCase();
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getTitle().toLowerCase().contains(k)) {
                found.add(items.get(i));
            }
        }
        return found;
    }

    public void borrowItem(String id, String borrower) throws ItemNotAvailableException {
        LibraryItem item = findById(id);
        if (item == null) {
            throw new ItemNotAvailableException("Item not found.");
        }
        if (!item.isAvail()) {
            throw new ItemNotAvailableException("Already borrowed by " + item.getBorrower());
        }
        item.setAvail(false);
        item.setBorrower(borrower);
        fileHandler.saveData(items);
    }

    public double returnItem(String id, int days) throws ItemNotAvailableException {
        LibraryItem item = findById(id);
        if (item == null) {
            throw new ItemNotAvailableException("Item not found.");
        }
        if (item.isAvail()) {
            throw new ItemNotAvailableException("Item is already available.");
        }
        double fee = feeCalc.calcFee(item, days);
        item.setAvail(true);
        item.setBorrower("NONE");
        fileHandler.saveData(items);
        return fee;
    }
}