package org.example.practice1_invoice;

public class Invoice {

    private dao d;
    Invoice(dao d){
        this.d = d;
    }

    public int getNumberOfInvoiceLessThan(int amount){
        return d.getLowerThan(amount);
        // implementation logic
    }
}
