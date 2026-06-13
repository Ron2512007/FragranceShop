package dao;

import db.DBConnection;
import model.Game;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

public class GameDAO {

    public ArrayList<Game> getAllGames() {
        ArrayList<Game> games = new ArrayList<>();
        String sql = "SELECT game_id, game_name, game_type, min_bet, max_bet, is_active FROM games";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                games.add(new Game(
                        rs.getInt("game_id"),
                        rs.getString("game_name"),
                        rs.getString("game_type"),
                        rs.getDouble("min_bet"),
                        rs.getDouble("max_bet"),
                        rs.getBoolean("is_active")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error loading games: " + e.getMessage());
        }
        return games;
    }

    public HashMap<Integer, String> getGameMap() {
        HashMap<Integer, String> gameMap = new HashMap<>();
        String sql = "SELECT game_id, game_name FROM games WHERE is_active = true";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                gameMap.put(rs.getInt("game_id"), rs.getString("game_name"));
            }
        } catch (SQLException e) {
            System.out.println("Error loading game map: " + e.getMessage());
        }
        return gameMap;
    }

    public void showGames() {
        ArrayList<Game> games = getAllGames();
        System.out.println("\n--- Games List ---");
        if (games.isEmpty()) {
            System.out.println("No games found.");
            return;
        }
        games.forEach(g -> System.out.println(g));
    }
}
