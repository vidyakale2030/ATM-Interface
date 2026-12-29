
package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String type;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;

    public Transaction(String type, BigDecimal amount,
                       String description) {

        this.type = type;
        this.amount = amount;
        this.description = description;
        this.date = LocalDateTime.now();
    }

    public void displayTransaction() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("--------------------------------");
        System.out.println("Type        : " + type);
        System.out.println("Amount      : Rs. " + amount);
        System.out.println("Description : " + description);
        System.out.println("Date        : " + date.format(formatter));
    }
}
