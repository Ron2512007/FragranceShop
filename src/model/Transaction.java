package model;

public class Transaction {

    private int transactionId;
    private int playerId;
    private String playerName;
    private String transactionType;
    private double amount;
    private String transactionDate;
    private String paymentMethod;
    private String status;

    public Transaction(int transactionId, int playerId, String playerName, String transactionType,
                       double amount, String transactionDate, String paymentMethod, String status) {
        this.transactionId = transactionId;
        this.playerId = playerId;
        this.playerName = playerName;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionDate = transactionDate;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public int getTransactionId() { return transactionId; }
    public int getPlayerId() { return playerId; }
    public String getPlayerName() { return playerName; }
    public String getTransactionType() { return transactionType; }
    public double getAmount() { return amount; }
    public String getTransactionDate() { return transactionDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return transactionId + " | Player: " + playerName + " | " + transactionType +
               " | $" + String.format("%.2f", amount) + " | " + paymentMethod + " | " + status;
    }
}
