import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("   WELCOME TO SMARTBILL CALCULATOR SYSTEM ");
        System.out.println("=========================================");

        int itemCount = getValidPositiveInt(scanner, "Enter the number of items: ");

        double[] prices = new double[itemCount];
        int[] quantities = new int[itemCount];

        for (int i = 0; i < itemCount; i++) {
            System.out.println("\n--- Item " + (i + 1) + " ---");
            prices[i] = getValidPositiveDouble(scanner, "Enter price per unit ($): ");
            quantities[i] = getValidPositiveInt(scanner, "Enter quantity: ");
        }

        System.out.println("\nCustomer Types:");
        System.out.println("1. Regular (5% discount)");
        System.out.println("2. Premium (15% discount)");
        System.out.println("3. VIP (25% discount)");
        int customerType = getValidCustomerType(scanner);

        double subtotal = calculateSubtotal(prices, quantities);
        double discountRate = getDiscountRate(customerType);
        double discountAmount = subtotal * discountRate;
        double taxableAmount = subtotal - discountAmount;
        double taxAmount = taxableAmount * 0.08;
        double finalTotal = taxableAmount + taxAmount;

        displayReceipt(prices, quantities, subtotal, discountRate, discountAmount, taxAmount, finalTotal);

        scanner.close();
    }

    private static int getValidPositiveInt(Scanner scanner, String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value > 0) break;
            } else {
                scanner.next();
            }
            System.out.println("Invalid input. Please enter a positive whole number.");
        }
        return value;
    }

    private static double getValidPositiveDouble(Scanner scanner, String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                if (value > 0) break;
            } else {
                scanner.next();
            }
            System.out.println("Invalid input. Please enter a positive numerical amount.");
        }
        return value;
    }

    private static int getValidCustomerType(Scanner scanner) {
        int choice;
        while (true) {
            System.out.print("Select customer type (1-3): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice >= 1 && choice <= 3) break;
            } else {
                scanner.next();
            }
            System.out.println("Invalid selection. Choose 1, 2, or 3.");
        }
        return choice;
    }

    private static double calculateSubtotal(double[] prices, int[] quantities) {
        double sum = 0;
        for (int i = 0; i < prices.length; i++) {
            sum += prices[i] * quantities[i];
        }
        return sum;
    }

    private static double getDiscountRate(int customerType) {
        switch (customerType) {
            case 2:
                return 0.15;
            case 3:
                return 0.25;
            case 1:
            default:
                return 0.05;
        }
    }

    private static void displayReceipt(double[] prices, int[] quantities, double subtotal, 
                                       double discountRate, double discountAmount, 
                                       double taxAmount, double finalTotal) {
        System.out.println("\n=========================================");
        System.out.println("             INVOICE SUMMARY             ");
        System.out.println("=========================================");
        System.out.printf("%-10s %-10s %-10s %-10s\n", "Item #", "Price", "Qty", "Total");
        System.out.println("-----------------------------------------");

        for (int i = 0; i < prices.length; i++) {
            double lineTotal = prices[i] * quantities[i];
            System.out.printf("%-10d $%-9.2f %-10d $%-9.2f\n", (i + 1), prices[i], quantities[i], lineTotal);
        }

        System.out.println("-----------------------------------------");
        System.out.printf("Subtotal:            $%.2f\n", subtotal);
        System.out.printf("Discount (%.0f%%):     -$%.2f\n", (discountRate * 100), discountAmount);
        System.out.printf("Sales Tax (8%%):      +$%.2f\n", taxAmount);
        System.out.println("-----------------------------------------");
        System.out.printf("GRAND TOTAL:         $%.2f\n", finalTotal);
        System.out.println("=========================================");
    }
}