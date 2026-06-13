package model;

public class Player {

    private int playerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String city;
    private double balance;
    private int points;

    public Player(int playerId, String firstName, String lastName, String email, String phone, String city, double balance, int points) {
        this.playerId = playerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.city = city;
        this.balance = balance;
        this.points = points;
    }

    public int getPlayerId() { return playerId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCity() { return city; }
    public double getBalance() { return balance; }
    public int getPoints() { return points; }

    @Override
    public String toString() {
        return playerId + " | " + firstName + " " + lastName + " | " + city +
               " | Balance: $" + String.format("%.2f", balance) + " | Points: " + points;
    }
}
