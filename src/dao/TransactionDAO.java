package dao;

import db.DBConnection;
import model.Transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class TransactionDAO {

    public ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> transactions = new ArrayList<>();
        String sql =
                "SELECT t.transaction_id, t.player_id, " +
                "CONCAT(p.first_name, ' ', p.last_name) AS player_name, " +
                "t.transaction_type, t.amount, t.transaction_date, t.payment_method, t.transaction_status " +
                "FROM transactions t " +
                "JOIN players p ON t.player_id = p.player_id " +
                "ORDER BY t.transaction_date DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("transaction_id"),
                        rs.getInt("player_id"),
                        rs.getString("player_name"),
                        rs.getString("transaction_type"),
                        rs.getDouble("amount"),
                        rs.getString("transaction_date"),
                        rs.getString("payment_method"),
                        rs.getString("transaction_status")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error loading transactions: " + e.getMessage());
        }
        return transactions;
    }

    public void showTransactions() {
        ArrayList<Transaction> transactions = getAllTransactions();
        System.out.println("\n--- Transactions List ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        transactions.forEach(t -> System.out.println(t));
    }

    public void addTransaction(Scanner sc) {
        System.out.print("Player ID: ");
        int playerId;
        try {
            playerId = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Player ID.");
            return;
        }

        System.out.print("Type (Deposit/Withdrawal): ");
        String type = sc.nextLine().trim();
        if (!type.equals("Deposit") && !type.equals("Withdrawal")) {
            System.out.println("Type must be Deposit or Withdrawal.");
            return;
        }

        System.out.print("Amount: ");
        double amount;
        try {
            amount = Double.parseDouble(sc.nextLine().trim());
            if (amount <= 0) {
                System.out.println("Amount must be positive.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return;
        }

        System.out.print("Payment Method (Cash/Credit/Transfer): ");
        String paymentMethod = sc.nextLine().trim();
        if (paymentMethod.isEmpty()) {
            System.out.println("Payment method is required.");
            return;
        }

        String sql = "INSERT INTO transactions (player_id, transaction_type, amount, transaction_date, payment_method, transaction_status) VALUES (?, ?, ?, NOW(), ?, 'Approved')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, playerId);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.setString(4, paymentMethod);

            ps.executeUpdate();
            System.out.println("Transaction added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding transaction: " + e.getMessage());
        }
    }
}
