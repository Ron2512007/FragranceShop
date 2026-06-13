package dao;

import db.DBConnection;
import model.Bet;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class BetDAO {

    public ArrayList<Bet> getAllBets() {
        ArrayList<Bet> bets = new ArrayList<>();
        String sql =
                "SELECT b.bet_id, b.player_id, " +
                "CONCAT(p.first_name, ' ', p.last_name) AS player_name, " +
                "b.game_id, g.game_name, b.bet_time, b.bet_amount, b.payout_amount, b.result " +
                "FROM bets b " +
                "JOIN players p ON b.player_id = p.player_id " +
                "JOIN games g ON b.game_id = g.game_id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                bets.add(new Bet(
                        rs.getInt("bet_id"),
                        rs.getInt("player_id"),
                        rs.getString("player_name"),
                        rs.getInt("game_id"),
                        rs.getString("game_name"),
                        rs.getString("bet_time"),
                        rs.getDouble("bet_amount"),
                        rs.getDouble("payout_amount"),
                        rs.getString("result")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error loading bets: " + e.getMessage());
        }
        return bets;
    }

    public void showBets() {
        ArrayList<Bet> bets = getAllBets();
        System.out.println("\n--- Bets List ---");
        if (bets.isEmpty()) {
            System.out.println("No bets found.");
            return;
        }
        bets.forEach(b -> System.out.println(b));
    }

    public void addBet(Scanner sc) {
        System.out.print("Player ID: ");
        int playerId;
        try {
            playerId = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Player ID.");
            return;
        }

        System.out.print("Game ID: ");
        int gameId;
        try {
            gameId = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Game ID.");
            return;
        }

        System.out.print("Bet Amount: ");
        double betAmount;
        try {
            betAmount = Double.parseDouble(sc.nextLine().trim());
            if (betAmount <= 0) {
                System.out.println("Bet amount must be positive.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid bet amount.");
            return;
        }

        System.out.print("Payout Amount: ");
        double payoutAmount;
        try {
            payoutAmount = Double.parseDouble(sc.nextLine().trim());
            if (payoutAmount < 0) {
                System.out.println("Payout amount must be 0 or positive.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid payout amount.");
            return;
        }

        System.out.print("Result (Win/Loss/Draw): ");
        String result = sc.nextLine().trim();
        if (!result.equals("Win") && !result.equals("Loss") && !result.equals("Draw")) {
            System.out.println("Result must be Win, Loss, or Draw.");
            return;
        }

        String sql = "INSERT INTO bets (player_id, game_id, bet_time, bet_amount, payout_amount, result) VALUES (?, ?, NOW(), ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, playerId);
            ps.setInt(2, gameId);
            ps.setDouble(3, betAmount);
            ps.setDouble(4, payoutAmount);
            ps.setString(5, result);

            ps.executeUpdate();
            System.out.println("Bet added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding bet: " + e.getMessage());
        }
    }
}
