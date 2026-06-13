package model;

public class Bet {

    private int betId;
    private int playerId;
    private String playerName;
    private int gameId;
    private String gameName;
    private String betTime;
    private double betAmount;
    private double payoutAmount;
    private String result;

    public Bet(int betId, int playerId, String playerName, int gameId, String gameName,
               String betTime, double betAmount, double payoutAmount, String result) {
        this.betId = betId;
        this.playerId = playerId;
        this.playerName = playerName;
        this.gameId = gameId;
        this.gameName = gameName;
        this.betTime = betTime;
        this.betAmount = betAmount;
        this.payoutAmount = payoutAmount;
        this.result = result;
    }

    public int getBetId() { return betId; }
    public int getPlayerId() { return playerId; }
    public String getPlayerName() { return playerName; }
    public int getGameId() { return gameId; }
    public String getGameName() { return gameName; }
    public String getBetTime() { return betTime; }
    public double getBetAmount() { return betAmount; }
    public double getPayoutAmount() { return payoutAmount; }
    public String getResult() { return result; }

    @Override
    public String toString() {
        return betId + " | Player: " + playerName + " | Game: " + gameName +
               " | Bet: $" + String.format("%.2f", betAmount) +
               " | Payout: $" + String.format("%.2f", payoutAmount) +
               " | Result: " + result;
    }
}
