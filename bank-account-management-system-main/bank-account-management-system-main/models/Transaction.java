package models;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private String detail;
    private LocalDateTime timestamp;

    public Transaction(String detail) {
        this.detail = detail;
        this.timestamp = LocalDateTime.now();
    }

    public String toString() {
        return timestamp + " - " + detail;
    }
}
