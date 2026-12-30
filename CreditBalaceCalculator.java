/*
 * Program Title:   Credit Balance Calculator
 * Programmer:      Neda Monshedi
 * Compiled Date:   10/25/2025
 * Due Date:        11/07/2025
 *
 * Description:
 *   Calculates the new balance for each department-store customer based on
 *   beginning balance, total charges, total credits, and credit limit, then
 *   reports whether the credit limit was exceeded and prints a final summary.
 */
package creditbalancecalculator;

import java.util.Scanner;

public class CreditBalanceCalculator {

    public static void main(String[] args) {
        System.out.println("Welcome to the credit balance calculator.");
        System.out.println("This program calculates each customer's new balance and checks");
        System.out.println("whether the credit limit has been exceeded.");
        System.out.println("Enter account number to start, or -9999 to end the program.");
        System.out.println();

        int totalCustomers = 0;
        int totalExceeded = 0;

        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.print("Enter account number or -9999 to quit >> ");
                if (!input.hasNextLine()) {
                    break;
                }

                String accountNumber = input.nextLine().trim();
                if (accountNumber.equals("-9999")) {
                    break;
                }

                double beginningBalance = readDouble(input, "Enter balance at the beginning of the month >> ");
                double totalCharged = readDouble(input, "Enter total of all items charged by customer this month >> ");
                double totalCredits = readDouble(input, "Enter total of all credits applied to customer's account this month >> ");
                double creditLimit = readDouble(input, "Enter allowed credit limit >> ");
                System.out.println();

                double newBalance = calculateNewBalance(beginningBalance, totalCharged, totalCredits);
                System.out.printf("New balance is %.2f%n", newBalance);

                boolean exceeded = checkLimitExceed(creditLimit, newBalance);
                if (exceeded) {
                    totalExceeded++;
                }

                totalCustomers++;
                System.out.println();
            }
        }

        summaryInformation(totalCustomers, totalExceeded);
    }

    private static double readDouble(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }

    public static double calculateNewBalance(double beginningBalance, double totalCharged, double totalCredits) {
        return beginningBalance + totalCharged - totalCredits;
    }

    public static boolean checkLimitExceed(double creditLimit, double newBalance) {
        if (creditLimit < newBalance) {
            System.out.println("****Credit limit exceeded****");
            return true;
        }
        System.out.println("Credit limit not exceeded");
        return false;
    }

    public static void summaryInformation(int totalCustomers, int totalExceeded) {
        System.out.println("Total customers processed : " + totalCustomers);
        System.out.println("Customers who exceeded credit limit this month : " + totalExceeded);
    }
}
