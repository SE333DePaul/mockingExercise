package org.example.practice0_motivation;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SqlInvoiceDao implements InvoiceDao {

    private final Database database;

    public SqlInvoiceDao(Database database) {
        this.database = database;
    }

    @Override
    public void save(Invoice invoice) {
        database.withSql(() -> {
            Connection conn = database.getConnection();

            try (PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO shoppingcart(type, name, quantity, priceperunit) VALUES (?, ?, ?, ?)"
            )) {
                stmt.setString(1, "invoice");
                stmt.setString(2, invoice.getCustomerId());
                stmt.setInt(3, 1);
                stmt.setDouble(4, invoice.getAmount());

                stmt.execute();
                conn.commit();
            }
            return null;
        });
    }
}