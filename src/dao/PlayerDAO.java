package dao;

import db.DBConnection;
import model.Player;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class PlayerDAO {

    public ArrayList<Player> getAllPlayers() {
        ArrayList<Player> players = new ArrayList<>();
        String sql = "SELECT player_id, first_name, last_name, email, phone, city, balance, points FROM players";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                players.add(new Player(
                        rs.getInt("player_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("city"),
                        rs.getDouble("balance"),
                        rs.getInt("points")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error loading players: " + e.getMessage());
        }
        return players;
    }

    public void showPlayers() {
        ArrayList<Player> players = getAllPlayers();
        System.out.println("\n--- Players List ---");
        if (players.isEmpty()) {
            System.out.println("No players found.");
            return;
        }
        players.forEach(p -> System.out.println(p));
    }

    public void addPlayer(Scanner sc) {
        System.out.print("First Name: ");
        String firstName = sc.nextLine().trim();

        System.out.print("Last Name: ");
        String lastName = sc.nextLine().trim();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            System.out.println("First and last name are required.");
            return;
        }

        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();

        System.out.print("City: ");
        String city = sc.nextLine().trim();

        System.out.print("Starting Balance: ");
        double balance;
        try {
            balance = Double.parseDouble(sc.nextLine().trim());
            if (balance < 0) {
                System.out.println("Balance must be a positive number.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid balance amount.");
            return;
        }

        String sql = "INSERT INTO players (first_name, last_name, email, phone, city, balance, points, join_date) VALUES (?, ?, ?, ?, ?, ?, 0, CURDATE())";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, city);
            ps.setDouble(6, balance);

            ps.executeUpdate();
            System.out.println("Player added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding player: " + e.getMessage());
        }
    }

    public void updatePlayer(Scanner sc) {
        System.out.print("Enter Player ID to update: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }

        System.out.print("New First Name: ");
        String firstName = sc.nextLine().trim();

        System.out.print("New Last Name: ");
        String lastName = sc.nextLine().trim();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            System.out.println("First and last name are required.");
            return;
        }

        System.out.print("New Phone: ");
        String phone = sc.nextLine().trim();

        System.out.print("New City: ");
        String city = sc.nextLine().trim();

        String sql = "UPDATE players SET first_name=?, last_name=?, phone=?, city=? WHERE player_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, phone);
            ps.setString(4, city);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Player updated successfully!");
            } else {
                System.out.println("Player not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error updating player: " + e.getMessage());
        }
    }

    public void deletePlayer(Scanner sc) {
        System.out.print("Enter Player ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }

        String sql = "DELETE FROM players WHERE player_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Player deleted successfully!");
            } else {
                System.out.println("Player not found.");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting player: " + e.getMessage());
        }
    }
}
