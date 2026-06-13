package model;

public class Game {

    private int gameId;
    private String gameName;
    private String gameType;
    private double minBet;
    private double maxBet;
    private boolean active;

    public Game(int gameId, String gameName, String gameType, double minBet, double maxBet, boolean active) {
        this.gameId = gameId;
        this.gameName = gameName;
        this.gameType = gameType;
        this.minBet = minBet;
        this.maxBet = maxBet;
        this.active = active;
    }

    public int getGameId() { return gameId; }
    public String getGameName() { return gameName; }
    public String getGameType() { return gameType; }
    public double getMinBet() { return minBet; }
    public double getMaxBet() { return maxBet; }
    public boolean isActive() { return active; }

    @Override
    public String toString() {
        return gameId + " | " + gameName + " | " + gameType +
               " | Min: $" + String.format("%.2f", minBet) +
               " | Max: $" + String.format("%.2f", maxBet) +
               " | " + (active ? "Active" : "Inactive");
    }
}
