package repository;

import entity.Transaction;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.Instant;

public class TransactionRepository {
    private final Connection connection = DataSource.getConnection();

    public void insertTransaction(Transaction toAdd) {
        try (var statement = connection.prepareStatement(
                "INSERT INTO transaction VALUES (?, ?, ?, ?)")
        ) {
            statement.setInt(1, toAdd.getId());
            statement.setTimestamp(2, java.sql.Timestamp.from(toAdd.getTransactionDate()));
            statement.setDouble(3, toAdd.getAmount());
            statement.setString(4, toAdd.getType().name());

            statement.executeUpdate();
            System.out.println("Transaction added");
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        var transaction = new Transaction(2, Instant.now(), 50000.0, Transaction.Type.CREDIT);
        var repository  = new TransactionRepository();
        repository.insertTransaction(transaction);
    }
}
