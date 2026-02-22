import java.util.Scanner;

public class TradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalTrades = 0;
        int totalWins = 0;
        int totalLosses = 0;
        int totalPips = 0;

        String[] weekDays = {
                "MONDAY",
                "TUESDAY",
                "WEDNESDAY",
                "THURSDAY",
                "FRIDAY"
        };

        System.out.println("================================================");
        System.out.println("                WEEKLY TRADE REPORT             ");
        System.out.println("================================================");

        for (String day : weekDays) {

            System.out.println("\n------------------ " + day + " ------------------");

            int wins = getValidInput(sc, "Enter number of winning trades      : ");
            int losses = getValidInput(sc, "Enter number of losing trades       : ");
            int pips = getValidInput(sc, "Enter total pips for the day (positive or negative): ");

            totalTrades += (wins + losses);
            totalWins += wins;
            totalLosses += losses;
            totalPips += pips;
        }

        double accuracy = 0;

        if (totalTrades > 0) {
            accuracy = ((double) totalWins / totalTrades) * 100;
        }

        System.out.println("\n================================================");
        System.out.println("                   FINAL SUMMARY                ");
        System.out.println("================================================");
        System.out.println("Total Trades  : " + totalTrades);
        System.out.println("Total Wins    : " + totalWins);
        System.out.println("Total Losses  : " + totalLosses);
        System.out.println("Total Pips    : " + totalPips);
        System.out.printf("Accuracy      : %.2f%%\n", accuracy);

        System.out.println("------------------------------------------------");

        if (accuracy >= 80) {
            System.out.println("Excellent performance! Keep up the great work!");
        } else {
            System.out.println("Focus on improving your analysis!");
            System.out.println("Stay consistent and keep learning.");
        }

        System.out.println("================================================");

        sc.close();
    }

    // Method for validated integer input
    public static int getValidInput(Scanner sc, String message) {

        int value;

        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                value = sc.nextInt();
                return value;
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                sc.next(); // Clear invalid input
            }
        }
    }
}