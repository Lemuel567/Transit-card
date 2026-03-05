import java.util.Scanner;

public class TransitCard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double cardBalance = 15.00;
        int failedAttempts = 0;
        final double RIDE_COST = 2.50;


        while (cardBalance >= RIDE_COST && failedAttempts < 3) {
            System.out.print("Do you want to take a ride? (Enter 1 for Yes, 0 for No): ");
            int choice = sc.nextInt();
            if (choice == 1) {
                cardBalance -= RIDE_COST;
                System.out.println("Ride successful, Remaining balance: " + cardBalance);
            } else {
                failedAttempts++;
                System.out.println("No ride taken. Warning: " + failedAttempts + "/3 inactivity marks.");
            }
        }

        System.out.println("Final balance: " + cardBalance);
        if (cardBalance < RIDE_COST) {
            System.out.println("Insufficient funds for another ride.");
        } else if (failedAttempts >= 3) {
            System.out.println("Session timed out due to inactivity.");
        }
        sc.close();
    }
}