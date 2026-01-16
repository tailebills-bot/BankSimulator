import java.util.Scanner;

public class BankSimulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = 100.00; // Starting balance
        boolean running = true;

        System.out.println("--- Welcome to Simple Bank ---");

        // The "Loop" that keeps the program running
        while (running) {
            System.out.println("\nCurrent Balance: $" + balance);
            System.out.println("1. Deposit | 2. Withdraw | 3. Exit");
            System.out.print("Choose an option: ");
            
            int choice = input.nextInt();

            // The "Logic" (Control Flow)
            if (choice == 1) {
                System.out.print("Enter deposit amount: ");
                double amount = input.nextDouble();
                balance = balance + amount;
                System.out.println("Success!");
            } 
            else if (choice == 2) {
                System.out.print("Enter withdrawal amount: ");
                double amount = input.nextDouble();
                
                // Logic to check if you have enough money
                if (amount > balance) {
                    System.out.println("Error: Insufficient funds.");
                } else {
                    balance = balance - amount;
                    System.out.println("Success!");
                }
            } 
            else if (choice == 3) {
                running = false;
                System.out.println("Goodbye!");
            } 
            else {
                System.out.println("Invalid option. Try again.");
            }
        }
    }
}


