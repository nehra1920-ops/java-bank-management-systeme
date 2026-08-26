
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Bank bank = new Bank();

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("==================================================");
            System.out.println("              WELCOME TO BANK SYSTEM");
            System.out.println("==================================================");
            System.out.println();
            System.out.println("1. CREATE ACCOUNT");
            System.out.println("2. LOGIN");
            System.out.println("3. EXIT");
            System.out.println();
            System.out.print("Enter your choice: ");

            int option = input.nextInt();

            switch (option) {

                case 1:

                    System.out.println();
                    System.out.println("==================================================");
                    System.out.println("                CREATE ACCOUNT");
                    System.out.println("==================================================");
                    System.out.println();

                    System.out.print("Enter your name: ");
                    String name = input.next();

                    System.out.print("Enter your Starting bankBalance: ");
                    double bankBalnce = input.nextDouble();

                    System.out.print("Enter your account number: ");
                    int initialAccountNumber = input.nextInt();

                    System.out.print("Enter your Pin: ");
                    long initialPin = input.nextLong();

                    bank.createAccount(
                            name,
                            bankBalnce,
                            initialAccountNumber,
                            initialPin
                    );

                    System.out.println();
                    System.out.println("==================================================");
                    System.out.println("       YOUR ACCOUNT IS CREATED SUCCESSFULLY");
                    System.out.println("==================================================");
                    System.out.println();
                    System.out.println("       PLEASE NOW LOGIN TO YOUR ACCOUNT");
                    System.out.println();

                    break;


                case 2:

                    System.out.println();
                    System.out.println("==================================================");
                    System.out.println("                    LOGIN");
                    System.out.println("==================================================");
                    System.out.println();

                    System.out.print("Enter your Account number: ");
                    int accountNumber = input.nextInt();

                    Account loggedInAccount = bank.findAccount(accountNumber);

                    if (loggedInAccount == null) {

                        System.out.println();
                        System.out.println("------------------------------------------");
                        System.out.println("       INVALID ACCOUNT NUMBER");
                        System.out.println("------------------------------------------");

                    } else {

                        System.out.print("Enter your pin: ");
                        long accountPin = input.nextLong();

                        boolean authentification =
                                loggedInAccount.verifyPin(accountPin);

                        if (authentification) {

                            System.out.println();
                            System.out.println("==================================================");
                            System.out.println("                LOGIN SUCCESSFUL");
                            System.out.println("==================================================");

                            boolean loggedIn = true;

                            while (loggedIn) {

                                System.out.println();
                                System.out.println("==================================================");
                                System.out.println("                 BANKING MENU");
                                System.out.println("==================================================");
                                System.out.println();
                                System.out.println("1. CHECK BANK BALANCE");
                                System.out.println("2. DEPOSIT MONEY");
                                System.out.println("3. WITHDRAW MONEY");
                                System.out.println("4. TRANSFER MONEY");
                                System.out.println("5. TRANSACTION HISTORY");
                                System.out.println("6. LOGOUT");
                                System.out.println();
                                System.out.print("Enter your choice: ");

                                int Options = input.nextInt();

                                switch (Options) {

                                    case 1 -> {

                                        System.out.println();
                                        System.out.println("------------------------------------------");
                                        System.out.println("              ACCOUNT BALANCE");
                                        System.out.println("------------------------------------------");

                                        System.out.println(
                                                "Your Bank Balance: "
                                                        + loggedInAccount.checkBalance()
                                        );

                                        System.out.println("------------------------------------------");
                                    }


                                    case 2 -> {

                                        System.out.println();
                                        System.out.println("------------------------------------------");
                                        System.out.println("                DEPOSIT");
                                        System.out.println("------------------------------------------");

                                        System.out.print(
                                                "Please Enter Deposit Amount: "
                                        );

                                        double amount = input.nextDouble();

                                        loggedInAccount.deposit(amount);

                                        System.out.println("------------------------------------------");
                                    }


                                    case 3 -> {

                                        System.out.println();
                                        System.out.println("------------------------------------------");
                                        System.out.println("               WITHDRAWAL");
                                        System.out.println("------------------------------------------");

                                        System.out.print(
                                                "Please Enter Withdrawal Amount: "
                                        );

                                        double amount1 = input.nextDouble();

                                        loggedInAccount.withDrawl(amount1);

                                        System.out.println("------------------------------------------");
                                    }


                                    case 4 -> {

                                        System.out.println();
                                        System.out.println("------------------------------------------");
                                        System.out.println("              MONEY TRANSFER");
                                        System.out.println("------------------------------------------");

                                        int accountNumber1 =
                                                loggedInAccount.getAccountNumber();

                                        System.out.print(
                                                "Enter the receiver account number: "
                                        );

                                        int accountNumber2 = input.nextInt();

                                        System.out.print(
                                                "Enter the amount you want to transfer: "
                                        );

                                        double amount2 = input.nextDouble();

                                        bank.transferMoney(
                                                accountNumber1,
                                                accountNumber2,
                                                amount2
                                        );

                                        System.out.println("------------------------------------------");
                                    }


                                    case 5 -> {

                                        System.out.println();
                                        System.out.println("==================================================");
                                        System.out.println("              TRANSACTION HISTORY");
                                        System.out.println("==================================================");
                                        System.out.println();

                                        ArrayList<Transaction> history =
                                                loggedInAccount.getTransactionHistory();

                                        if (history.isEmpty()) {

                                            System.out.println(
                                                    "No transactions found."
                                            );

                                        } else {

                                            for (int i = 0;
                                                 i < history.size();
                                                 i++) {

                                                Transaction transaction =
                                                        history.get(i);

                                                System.out.println(transaction);
                                                System.out.println();
                                            }
                                        }

                                        System.out.println(
                                                "=================================================="
                                        );
                                    }


                                    case 6 -> {

                                        System.out.println();
                                        System.out.println("==================================================");
                                        System.out.println("          YOU ARE LOGGED OUT OF YOUR ACCOUNT");
                                        System.out.println("==================================================");
                                        System.out.println();

                                        loggedIn = false;
                                    }


                                    default ->
                                            System.out.println(
                                                    "Invalid Option"
                                            );
                                }
                            }

                        } else {

                            System.out.println();
                            System.out.println("------------------------------------------");
                            System.out.println("              LOGIN FAILED");
                            System.out.println("------------------------------------------");
                        }
                    }

                    break;


                case 3:

                    System.out.println();
                    System.out.println("==================================================");
                    System.out.println("        THANK YOU FOR USING OUR BANK");
                    System.out.println("              HAVE A GOOD DAY");
                    System.out.println("==================================================");

                    running = false;

                    break;


                default:

                    System.out.println();
                    System.out.println("------------------------------------------");
                    System.out.println("             INVALID OPTION");
                    System.out.println("------------------------------------------");
            }
        }

        input.close();
    }
}