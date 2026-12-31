import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Kopitiam Ah Seng Loyalty Card System");
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        // Create the card once so it keeps its stamps between orders.
        LoyaltyCard card = new LoyaltyCard(name);

        int choice = 0;
        while (choice != 4) {
            System.out.println(" ");
            System.out.println("1. Buy kopi  2. Redeem free kopi  3. Show card  4. Exit");
            System.out.print("Enter choice: ");
            choice = readNumber(input);

            if (choice == 1) {
                System.out.print("How many cups?: ");
                int cups = readNumber(input);
                card.buyDrinks(cups);
            } else if (choice == 2) {
                System.out.print("How many free cups to redeem? ");
                int cups = readNumber(input);
                card.redeem(cups);
            } else if (choice == 3) {
                card.showCard();
            } else if (choice == 4) {
                System.out.println("Terima kasih " + card.getOwnerName() + " Datang lagi.");
            } else {
                System.out.println("Invalid choice. Please enter 1 to 4");
            }
        }
        input.close();
    }

    // An invalid entry goes through the same checks as zero.
    private static int readNumber(Scanner input) {
        if (input.hasNextInt()) {
            return input.nextInt();
        }
        input.next();
        return 0;
    }
}

class LoyaltyCard {
    public static final double PRICE_PER_CUP = 2.80;
    public static final int STAMPS_FOR_FREE = 8;

    private String ownerName;
    private int stamps;
    private int freeDrinks;
    private double totalSpent;

    public LoyaltyCard(String ownerName) {
        this.ownerName = ownerName;
        stamps = 0;
        freeDrinks = 0;
        totalSpent = 0.0;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getStamps() {
        return stamps;
    }

    public int getFreeDrinks() {
        return freeDrinks;
    }

    public double getTotalSpent() {
        return totalSpent;
    }

    public void buyDrinks(int cups) {
        if (cups < 1 || cups > 20) {
            System.out.println("Invalid number of cups. Please enter 1 to 20.");
            return;
        }

        double cost = cups * PRICE_PER_CUP;
        totalSpent += cost;
        stamps += cups;
        System.out.printf("Bought %d cup(s) of kopi. Paid RM%.2f.%n", cups, cost);

        // For example, 17 stamps become 9, then 1. That earns 2 free drinks.
        while (stamps >= STAMPS_FOR_FREE) {
            stamps -= STAMPS_FOR_FREE;
            freeDrinks++;
            System.out.println("Card full! 1 free drink earned.");
        }
    }

    public void redeem(int cups) {
        if (cups < 1) {
            System.out.println("Please redeem at least 1 cup.");
        } else if (cups > freeDrinks) {
            System.out.println("Not enough free drinks. You have " + freeDrinks + ".");
        } else {
            freeDrinks -= cups;
            System.out.println("Enjoy your " + cups + " free kopi!"
                    + " Remaining free drinks: " + freeDrinks);
        }
    }

    public void showCard() {
        System.out.println(" ");
        System.out.println("  Kopitiam Ah Seng Loyalty Card");
        System.out.println("  Owner       : " + ownerName);
        System.out.print("  Stamps      : ");

        for (int slot = 1; slot <= STAMPS_FOR_FREE; slot++) {
            if (slot <= stamps) {
                System.out.print("[X]");
            } else {
                System.out.print("[ ]");
            }
        }
        System.out.println();
        System.out.println("  Free drinks : " + freeDrinks);
        System.out.printf("  Total spent : RM%.2f%n", totalSpent);
        System.out.println(" ");
    }
}
