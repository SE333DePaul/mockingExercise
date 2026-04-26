package org.example.practice0_motivation;

import java.sql.Connection;
import java.sql.ResultSet;

public class Main {

    public static void main(String[] args) {

        Database database = new Database();

        InvoiceDao dao = new SqlInvoiceDao(database);
        InvoiceGenerationService service =
                new InvoiceGenerationService(dao);

        // Generate invoice
        service.generateInvoice("CUST-001", 250.0);

        // Verify DB content (integration-style)
        database.withSql(() -> {
            Connection conn = database.getConnection();

            var stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM shoppingcart");

            while (rs.next()) {
                System.out.println("Type: " + rs.getString("type"));
                System.out.println("Customer: " + rs.getString("name"));
                System.out.println("Quantity: " + rs.getInt("quantity"));
                System.out.println("Price: " + rs.getDouble("priceperunit"));
                System.out.println("------");
            }

            return null;
        });

        database.close();
    }
}