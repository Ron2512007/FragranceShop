package reports;

import dao.BetDAO;
import dao.GameDAO;
import dao.PlayerDAO;
import dao.TransactionDAO;
import model.Bet;
import model.Game;
import model.Player;
import model.Transaction;

import java.util.*;
import java.util.stream.Collectors;

public class ReportManager {

    private final PlayerDAO playerDAO = new PlayerDAO();
    private final BetDAO betDAO = new BetDAO();
    private final GameDAO gameDAO = new GameDAO();
    private final TransactionDAO transactionDAO = new TransactionDAO();

    public void highBalancePlayers() {
        ArrayList<Player> players = playerDAO.getAllPlayers();

        System.out.println("\n--- Report: Players with Balance Over $500 (sorted by balance) ---");

        players.stream()
                .filter(p -> p.getBalance() > 500)
                .sorted((a, b) -> Double.compare(b.getBalance(), a.getBalance()))
                .forEach(p -> System.out.println(p));

        OptionalDouble avg = players.stream()
                .mapToDouble(Player::getBalance)
                .average();

        avg.ifPresent(a -> System.out.printf("Average balance across all players: $%.2f%n", a));
    }

    public void betsSummaryByResult() {
        ArrayList<Bet> bets = betDAO.getAllBets();

        System.out.println("\n--- Report: Bets Summary by Result ---");

        Map<String, Long> countByResult = bets.stream()
                .collect(Collectors.groupingBy(Bet::getResult, Collectors.counting()));

        Map<String, Double> totalByResult = bets.stream()
                .collect(Collectors.groupingBy(Bet::getResult, Collectors.summingDouble(Bet::getBetAmount)));

        countByResult.forEach((result, count) ->
                System.out.printf("%-6s | Count: %d | Total Bet: $%.2f%n",
                        result, count, totalByResult.getOrDefault(result, 0.0)));

        OptionalDouble maxBet = bets.stream()
                .mapToDouble(Bet::getBetAmount)
                .max();

        maxBet.ifPresent(m -> System.out.printf("Highest single bet: $%.2f%n", m));
    }

    public void topPlayersByPoints() {
        ArrayList<Player> players = playerDAO.getAllPlayers();

        System.out.println("\n--- Report: Top 5 Players by Points ---");

        players.stream()
                .sorted((a, b) -> Integer.compare(b.getPoints(), a.getPoints()))
                .limit(5)
                .forEach(p -> System.out.println(p.getFirstName() + " " + p.getLastName() + " | Points: " + p.getPoints()));

        players.stream()
                .max(Comparator.comparingInt(Player::getPoints))
                .ifPresent(p -> System.out.println("Top player: " + p.getFirstName() + " " + p.getLastName()));
    }

    public void activeGamesReport() {
        ArrayList<Game> games = gameDAO.getAllGames();

        System.out.println("\n--- Report: Active Games sorted by Min Bet ---");

        games.stream()
                .filter(Game::isActive)
                .sorted(Comparator.comparingDouble(Game::getMinBet))
                .forEach(g -> System.out.println(g));

        long tableCount = games.stream().filter(g -> g.getGameType().equals("Table")).count();
        long slotCount = games.stream().filter(g -> g.getGameType().equals("Slot")).count();

        System.out.println("Table games: " + tableCount + " | Slot games: " + slotCount);
    }

    public void depositWithdrawalSummary() {
        ArrayList<Transaction> transactions = transactionDAO.getAllTransactions();

        System.out.println("\n--- Report: Deposit vs Withdrawal Summary ---");

        Map<String, Double> totalByType = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getTransactionType,
                        Collectors.summingDouble(Transaction::getAmount)));

        totalByType.forEach((type, total) ->
                System.out.printf("%-12s | Total: $%.2f%n", type, total));

        long approvedCount = transactions.stream()
                .filter(t -> t.getStatus().equals("Approved"))
                .count();

        System.out.println("Approved transactions: " + approvedCount + " / " + transactions.size());
    }
}
