package org.example.practice0_motivation;

public class InvoiceGenerationService {

    private final InvoiceDao invoiceDao;

    public InvoiceGenerationService(InvoiceDao invoiceDao) {
        this.invoiceDao = invoiceDao;
    }

    public void generateInvoice(String customerId, double amount) {
        Invoice invoice = new Invoice(customerId, amount);
        invoiceDao.save(invoice);
    }
}