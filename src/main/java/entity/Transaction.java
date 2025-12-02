package entity;


import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.Instant;

@AllArgsConstructor
@Getter
@EqualsAndHashCode
@ToString
public class Transaction {
    public enum Type {
        DEBIT, CREDIT
    }
    private final int id;
    private final Instant transactionDate;
    private final double amount;
    private final Type type;
}
