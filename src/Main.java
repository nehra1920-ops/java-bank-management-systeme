import java.util.Scanner;
import java.util.SortedMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static String[] accountholdername = new String[5];
    static double[] bankbalance = new double[5];
    static int[] accountNumber = new int[5];
    static int numberOfAccounts = 0;

    public static void main(String[] args) {
        mainMenu();

    }

    static void mainMenu() {
        boolean running = true;
        while (running) {


            System.out.println("-----BANK MANAGEMENT SYSTEM-----");
            System.out.println("1.Create Account ");
            System.out.println("2.Depsoit Money");
            System.out.println("3.Withdraw Money");
            System.out.println("4.Check Your BankBalance");
            System.out.println("5.Check Account Details");
            System.out.println("6.EXIT");
            Scanner input = new Scanner(System.in);
            System.out.println("Please Select Your Choice");
            if (!input.hasNextInt()) {
                System.out.println("Invalid input");
                input.next();
            } else {
                int options = input.nextInt();


                switch (options) {
                    case 1 -> createAccount();
                    case 2 -> depsoitMoney();
                    case 3 -> withDrawMoney();
                    case 4 -> checkBankBalance();
                    case 5 -> accountDetails();
                    case 6 -> {
                        System.out.println("Thanks for  using our system !");
                        running = false;
                    }
                    default -> System.out.println("Invalid Option");

                }
            }

        }
    }

    static void createAccount() {
        Scanner input = new Scanner(System.in);
        if (numberOfAccounts >= accountholdername.length) {
            System.out.println("You Cannot Create A Account Now");
        } else {


            System.out.println("Please Enter Your Name");
            accountholdername[numberOfAccounts] = input.next();

            System.out.println("Enter Your Initial Balance");

            bankbalance[numberOfAccounts] = input.nextDouble();

            System.out.println("Enter your accountNumber ");
            accountNumber[numberOfAccounts] = input.nextInt();

            System.out.println("======================");
            System.out.println("Your account is created successfully");
            System.out.println("======================");

            numberOfAccounts = numberOfAccounts + 1;


        }
    }

    static void depsoitMoney() {
        Scanner input = new Scanner(System.in);


        if (numberOfAccounts == 0) {
            System.out.println("Create An account first ");
        } else {
            System.out.println("Give Your Account number");
            int userAccountNumber = input.nextInt();
            int accountfound = -1;
            for (int i = 0; i < numberOfAccounts ; i++) {
                if (accountNumber[i] == userAccountNumber) {
                    accountfound = i;
                }
            }
            if (accountfound == -1) {
                System.out.println("Invalid Number");
                return;
            }

            System.out.println("Enter the amount of Money you want to Deposit");
            int deposit = input.nextInt();
            if (deposit <= 0) {
                System.out.println("Invalid Number");
            } else {
                bankbalance[accountfound] = bankbalance[accountfound] + deposit;
                System.out.println("======YOUR  MONEY IS DEPOSIT SUCCESSFULLY=====");
                System.out.println("Updated bankBalace is = $" + bankbalance[accountfound]);
            }

        }

    }

    static void withDrawMoney() {

        Scanner input = new Scanner(System.in);
        if (numberOfAccounts == 0) {

            System.out.println("Create an Account First");
        } else {
            System.out.println("Enter Your Account Number");
            int useraccountnumber = input.nextInt();
            int accountfound = -1;
            for (int i = 0; i < numberOfAccounts ; i++) {
                if (accountNumber[i] == useraccountnumber) {
                    accountfound = i;
                }
            }
            if (accountfound == -1) {
                System.out.println("Invalid Account number");
                return;
            }
            System.out.println("Enter the Amount of Money You want to withDraw");
            int withDraw = input.nextInt();
            if (withDraw <= 0) {
                System.out.println("Invalid Input ");
            } else {
                if (withDraw > bankbalance[accountfound]) {
                    System.out.println("Insufficient BankBalance");
                } else {
                    bankbalance[accountfound] = bankbalance[accountfound] - withDraw;
                    System.out.println("========MONEY WITHDRAWN SUCCESSFULLY==========");
                    System.out.println("Your remaining bankBalance is= $" + bankbalance[accountfound]);
                    System.out.println("=======================");
                }
            }

        }


    }

    static void checkBankBalance() {

        Scanner input = new Scanner(System.in);
        if (numberOfAccounts == 0) {
            System.out.println("Create a Account First ");
        } else {
            System.out.println("Enter Your Account Number");
            int useraccountnumber = input.nextInt();
            int accountfound = -1;
            for (int i = 0; i < numberOfAccounts ; i++) {
                if (accountNumber[i] == useraccountnumber) {
                    accountfound = i;
                }
            }
            if (accountfound == -1) {
                System.out.println("Invalid Account number");
                return;
            }
            System.out.println("==========================");
            System.out.println("Your Current BankBalance is= $" + bankbalance[accountfound]);
            System.out.println("===========================");
        }


    }

    static void accountDetails() {
        Scanner input = new Scanner(System.in);

        if (numberOfAccounts == 0) {
            System.out.println("Create a Account First ");
        } else {
            System.out.println("Enter Your Account Number");
            int useraccountnumber = input.nextInt();
            int accountfound = -1;
            for (int i = 0; i <  numberOfAccounts ; i++) {
                if (accountNumber[i] == useraccountnumber) {
                    accountfound = i;
                }
            }
            if (accountfound == -1) {
                System.out.println("Invalid Account number");
                return;

            }
            System.out.println("=========================");
            System.out.println("===========ACCOUNT__DETAILS============");
            System.out.println("========================");
            System.out.println("OWNER OF THE ACCOUNT "+ accountholdername[accountfound]);
            System.out.println("CURRENT BANK BALANCE = $"+ bankbalance[accountfound]);
            System.out.println("ACCOUNT NUMBER "+ accountNumber[accountfound]);
            System.out.println("ACCOUNT STATUS ACTIVE");
        }


    }

}
