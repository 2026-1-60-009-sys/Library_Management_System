
package com.mycompany.library_management_system;


public class LateFeeCalculator {
      public double calcFee(LibraryItem item, int days) {
        if (item == null || days <= 0) {
            return 0.0;
        }
        if (item instanceof Book) {
            return days * 10.0;
        } else if (item instanceof Magazine) {
            return days * 5.0;
        } else {
            return 0.0;
        }
    }
}