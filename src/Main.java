import exceptions.InsufficientFundsException;
import exceptions.InvalidAccountException;
import exceptions.InvalidTransactionException;

import java.io.IOException;
import java.util.Scanner;

public  class Main {
    static Bank bank;
    static Scanner scanner;

    public static void main(String[] args) {
        try {
            bank = DataManager.loadAccountsFromFile();
            scanner = new Scanner(System.in);

            while (true) {
                showMenu();
                String choice = scanner.nextLine();
                handleMenuChoice(choice);
            }
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    private static void showMenu() {
        System.out.println("\n=== BANK ACCOUNT SYSTEM ===");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. View Balance");
        System.out.println("5. View Transaction History");
        System.out.println("6. Apply Monthly Interest & Fees");
        System.out.println("7. List All Accounts");
        System.out.println("8. Exit");
        System.out.print("Choose: ");
    }

    private static void handleMenuChoice(String choice) {
        try {
            switch (choice) {
                case "1": createAccount(); break;
                case "2": depositMoney(); break;
                case "3": withdrawMoney(); break;
                case "4": viewBalance(); break;
                case "5": viewTransactionHistory(); break;
                case "6": applyMonthlyProcessing(); break;
                case "7": listAllAccounts(); break;
                case "8":
                    DataManager.saveAccountsToFile(bank);
                    System.out.println("Data saved. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        } catch (InvalidAccountException | InsufficientFundsException | InvalidTransactionException | IOException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    private static void createAccount() throws InvalidAccountException {
        System.out.print("Holder name: ");
        String holder = scanner.nextLine();
        System.out.print("Type (savings/checking/credit): ");
        String type = scanner.nextLine();
        System.out.print("Initial balance: ");
        double balance = Double.parseDouble(scanner.nextLine());

        Account account = bank.createAccount(holder, type, balance);
        System.out.println(" Created: " + account.getAccountNumber());
    }

    private static void depositMoney() throws InvalidAccountException, InvalidTransactionException {
        System.out.print("Account number: ");
        String accNum = scanner.nextLine();
        System.out.print("Amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        //yh hai pariwar ka ref
        Account account = bank.getAccount(accNum);
        account.deposit(amount);
        System.out.println(" Deposited. New balance: $" + account.getBalance());
    }

    private static void withdrawMoney() throws InvalidAccountException, InsufficientFundsException, InvalidTransactionException {
        System.out.print("Account number: ");
        String accNum = scanner.nextLine();
        System.out.print("Amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        Account account = bank.getAccount(accNum);
        account.withdraw(amount);
        System.out.println(" Withdrawn. New balance: $" + account.getBalance());
    }

    private static void viewBalance() throws InvalidAccountException {
        System.out.print("Account number: ");
        String accNum = scanner.nextLine();
        Account account = bank.getAccount(accNum);
        System.out.println("Balance: $" + String.format("%.2f", account.getBalance()));
    }

    private static void viewTransactionHistory() throws InvalidAccountException {
        System.out.print("Account number: ");
        String accNum = scanner.nextLine();
        Account account = bank.getAccount(accNum);
        System.out.println("\nTransaction History:");
        for (Transaction t : account.getTransactionHistory()) {
            System.out.println("  " + t);
        }
    }

    private static void applyMonthlyProcessing() throws IOException {
        bank.monthlyProcessing();
        DataManager.saveAccountsToFile(bank);
        System.out.println(" Monthly processing complete");
    }

    private static void listAllAccounts() {
        System.out.println("\n=== ALL ACCOUNTS ===");
        for (Account account : bank.listAll()) {
            System.out.println(account);
        }
    }
}