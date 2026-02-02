import java.util.Scanner;

public class AuctionSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Vehicle Reg No: ");
        String reg = input.nextLine();

        System.out.print("Vehicle Cost: ");
        double cost = input.nextDouble();

        System.out.print("Deposits Made: ");
        double deposits = input.nextDouble();

        System.out.print("Expenses Incurred: ");
        double expenses = input.nextDouble();

        double highestBid = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter bid for bidder " + i + ": ");
            double bid = input.nextDouble();
            if (bid > highestBid) {
                highestBid = bid;
            }
        }

        double balance = cost - deposits;
        double profitOrLoss = highestBid - (cost + expenses);

        System.out.println("\nVEHICLE DETAILS");
        System.out.println("Reg No: " + reg);
        System.out.println("Highest Bid: " + highestBid);
        System.out.println("Balance Left: " + balance);

        if (profitOrLoss > 0)
            System.out.println("Profit: " + profitOrLoss);
        else
            System.out.println("Loss: " + Math.abs(profitOrLoss));
    }
}