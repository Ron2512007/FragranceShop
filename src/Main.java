import dao.BetDAO;
import dao.GameDAO;
import dao.PlayerDAO;
import dao.TransactionDAO;
import model.Player;
import reports.ReportManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Demo: ArrayList with Stream + Lambda
        ArrayList<Player> demoPlayers = new ArrayList<>();
        demoPlayers.add(new Player(0, "Demo", "Player One", "", "", "Tel Aviv", 1000.0, 50));
        demoPlayers.add(new Player(0, "Demo", "Player Two", "", "", "Haifa", 250.0, 10));

        System.out.println("Casino Sapir - Demo Players (Stream + Lambda):");
        demoPlayers.stream()
                .forEach(p -> System.out.println("  " + p.getFirstName() + " " + p.getLastName() + " | " + p.getCity()));

        // Demo: HashMap with Lambda
        HashMap<Integer, String> gameMap = new GameDAO().getGameMap();
        System.out.println("\nAvailable Games (HashMap + Lambda):");
        gameMap.forEach((id, name) -> System.out.println("  " + id + " | " + name));

        PlayerDAO playerDAO = new PlayerDAO();
        BetDAO betDAO = new BetDAO();
        TransactionDAO transactionDAO = new TransactionDAO();
        ReportManager reportManager = new ReportManager();

        int choice;

        do {
            printMenu();
            choice = readChoice(sc);

            switch (choice) {
                case 1:
                    playerDAO.addPlayer(sc);
                    break;
                case 2:
                    playerDAO.showPlayers();
                    break;
                case 3:
                    playerDAO.updatePlayer(sc);
                    break;
                case 4:
                    playerDAO.deletePlayer(sc);
                    break;
                case 5:
                    new GameDAO().showGames();
                    break;
                case 6:
                    betDAO.addBet(sc);
                    break;
                case 7:
                    betDAO.showBets();
                    break;
                case 8:
                    transactionDAO.addTransaction(sc);
                    break;
                case 9:
                    transactionDAO.showTransactions();
                    break;
                case 10:
                    reportManager.highBalancePlayers();
                    break;
                case 11:
                    reportManager.betsSummaryByResult();
                    break;
                case 12:
                    reportManager.topPlayersByPoints();
                    break;
                case 13:
                    reportManager.activeGamesReport();
                    break;
                case 14:
                    reportManager.depositWithdrawalSummary();
                    break;
                case 15:
                    System.out.println("Goodbye! Thank you for using Casino Sapir.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 15);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n==============================");
        System.out.println("      CASINO SAPIR SYSTEM");
        System.out.println("==============================");
        System.out.println("--- PLAYERS ---");
        System.out.println("1.  Add Player");
        System.out.println("2.  Show All Players");
        System.out.println("3.  Update Player");
        System.out.println("4.  Delete Player");
        System.out.println("--- GAMES & BETS ---");
        System.out.println("5.  Show Games");
        System.out.println("6.  Add Bet");
        System.out.println("7.  Show All Bets");
        System.out.println("--- TRANSACTIONS ---");
        System.out.println("8.  Add Transaction");
        System.out.println("9.  Show All Transactions");
        System.out.println("--- REPORTS ---");
        System.out.println("10. High Balance Players");
        System.out.println("11. Bets Summary by Result");
        System.out.println("12. Top 5 Players by Points");
        System.out.println("13. Active Games Report");
        System.out.println("14. Deposit vs Withdrawal Summary");
        System.out.println("------------------------------");
        System.out.println("15. Exit");
        System.out.print("Choose: ");
    }

    private static int readChoice(Scanner sc) {
        try {
            int choice = Integer.parseInt(sc.nextLine().trim());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
