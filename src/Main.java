import java.util.ArrayList;
import java.util.Scanner;
import java.util.SortedMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

//    static ArrayList<String> accountholdername =new ArrayList<>();
//    static ArrayList<Double> bankbalance= new ArrayList<>();
//    static ArrayList<Integer>accountNumber =new ArrayList<>() ;
//    static ArrayList<Integer> pin = new ArrayList<>();
//    static ArrayList<ArrayList<String>> transactionHistory = new ArrayList<>();


    public static void main(String[] args) {
//        main.menu();
        Bank account1 = new Bank();
        account1.createAccount("shrey",1000.0, 101, 101);
        System.out.println(account1);
        Bank account2 = new Bank();
        account1.createAccount("shreya",10000.0, 102, 102);
        System.out.println(account2);
        Account found = account1.findAccount(101);
        if (found != null){
            System.out.println("account found");
        }
        else {
            System.out.println("Account doesn't found");
        }



    }
}
//
//    static void mainMenu() {
//        boolean running = true;
//        while (running) {
//
//
//            System.out.println("-----BANK MANAGEMENT SYSTEM-----");
//            System.out.println("1.Create Account ");
//            System.out.println("2.Depsoit Money");
//            System.out.println("3.Withdraw Money");
//            System.out.println("4.Check Your BankBalance");
//            System.out.println("5.Check Account Details");
//            System.out.println("6.Transaction History");
//            System.out.println("7.Tranfer Money");
//            System.out.println("8.EXIT");
//            Scanner input = new Scanner(System.in);
//            System.out.println("Please Select Your Choice");
//            if (!input.hasNextInt()) {
//                System.out.println("Invalid input");
//                input.next();
//            } else {
//                int options = input.nextInt();
//
//
//                switch (options) {
//                    case 1 -> createAccount();
//                    case 2 -> depsoitMoney();
//                    case 3 -> withDrawMoney();
//                    case 4 -> checkBankBalance();
//                    case 5 -> accountDetails();
//                    case 6 -> transactionHistory();
//                    case 7 -> transferMoney();
//                    case 8 -> {
//                        System.out.println("Thanks for  using our system !");
//                        running = false;
//                    }
//                    default -> System.out.println("Invalid Option");
//
//                }
//            }
//
//        }
//    }
//
//    static void createAccount() {
//        Scanner input = new Scanner(System.in);
//
//
//            System.out.println("Please Enter Your Name");
//            accountholdername.add(input.next());
//
//
//            System.out.println("Enter Your Initial Balance");
//            bankbalance.add(input.nextDouble());
//
//            System.out.println("Enter your accountNumber ");
//            accountNumber.add(input.nextInt());
//            System.out.println("Enter your accountPIN");
//            pin.add(input.nextInt());
//
//            transactionHistory.add(new ArrayList<>());
//
//
//            System.out.println("======================");
//            System.out.println("Your account is created successfully");
//            System.out.println("======================");
//
//
//
//        }
//
//
//    static void depsoitMoney() {
//        Scanner input = new Scanner(System.in);
//
//
//        if (accountholdername.size() <= 0) {
//            System.out.println("Create An account first ");
//        } else {
//            System.out.println("Give Your Account number");
//            int userAccountNumber = input.nextInt();
//            int accountfound = -1;
//            for (int i = 0; i < accountNumber.size(); i++) {
//                if (accountNumber.get(i) == userAccountNumber) {
//                    accountfound = i;
//                    break;
//                }
//            }
//            if (accountfound == -1) {
//                System.out.println("Invalid Number");
//                return;
//            }
//            System.out.println("Enter your PIN please: ");
//            int userPin = input.nextInt();
//            if(pin.get(accountfound)==userPin) {
//
//                System.out.println("Enter the amount of Money you want to Deposit");
//                double deposit = input.nextDouble();
//                if (deposit <= 0) {
//                    System.out.println("Invalid Number");
//                } else {
//                    deposit = bankbalance.get(accountfound) + deposit;
//                    bankbalance.set(accountfound, deposit);
//                transactionHistory.get(accountfound).add("depsoit = $"+ deposit);
//                    System.out.println("======YOUR  MONEY IS DEPOSIT SUCCESSFULLY=====");
//                    System.out.println("Updated bankBalace is = $" + bankbalance.get(accountfound));
//
//                }
//            }
//            else {
//                System.out.println("WRONG PIN");
//            }
//
//            }
//
//        }
//
//
//    static void withDrawMoney() {
//
//        Scanner input = new Scanner(System.in);
//        if (accountholdername.size()<=0) {
//
//            System.out.println("Create an Account First");
//        } else {
//            System.out.println("Enter Your Account Number");
//            int useraccountnumber = input.nextInt();
//            int accountfound = -1;
//            for (int i = 0; i < accountNumber.size(); i++) {
//                if (accountNumber.get(i) == useraccountnumber) {
//                    accountfound = i;
//                    break;
//                }
//            }
//            if (accountfound == -1) {
//                System.out.println("Invalid Account number");
//                return;
//            }
//            System.out.println("Enter your PIN please: ");
//            int userPin = input.nextInt();
//            if(pin.get(accountfound)==userPin) {
//            System.out.println("Enter the Amount of Money You want to withDraw");
//            double withDraw = input.nextDouble();
//            if (withDraw <= 0) {
//                System.out.println("Invalid Input ");
//            } else {
//                if (withDraw > bankbalance.get(accountfound)) {
//                    System.out.println("Insufficient BankBalance");
//                } else {
//                    withDraw = bankbalance.get(accountfound) - withDraw;
//                    bankbalance.set(accountfound, withDraw);
//                    transactionHistory.get(accountfound).add("withDraw = $" + withDraw);
//
//                    System.out.println("========MONEY WITHDRAWN SUCCESSFULLY==========");
//                    System.out.println("Your remaining bankBalance is= $" + bankbalance.get(accountfound));
//                    System.out.println("=======================");
//                }
//            }
//
//        }
//            else {
//                System.out.println("Wrong Pin");
//            }
//        }
//
//
//
//    }
//
//    static void checkBankBalance() {
//
//        Scanner input = new Scanner(System.in);
//        if (accountholdername.size()<=0) {
//            System.out.println("Create a Account First ");
//        } else {
//            System.out.println("Enter Your Account Number");
//            int useraccountnumber = input.nextInt();
//            int accountfound = -1;
//            for (int i = 0; i < accountNumber.size(); i++) {
//                if (accountNumber.get(i) == useraccountnumber) {
//                    accountfound = i;
//                    break;
//                }
//            }
//            if (accountfound == -1) {
//                System.out.println("Invalid Account number");
//                return;
//            }
//            System.out.println("Enter your PIN please: ");
//            int userPin = input.nextInt();
//            if (pin.get(accountfound) == userPin) {
//                System.out.println("==========================");
//                System.out.println("Your Current BankBalance is= $" + bankbalance.get(accountfound));
//                System.out.println("===========================");
//            }
//            else {
//                System.out.println("Wrong Pin");
//            }
//
//        }
//
//    }
//
//    static void accountDetails() {
//        Scanner input = new Scanner(System.in);
//
//        if (accountholdername.size()<= 0) {
//            System.out.println("Create a Account First ");
//        } else {
//            System.out.println("Enter Your Account Number");
//            int useraccountnumber = input.nextInt();
//            int accountfound = -1;
//            for (int i = 0; i < accountNumber.size(); i++) {
//                if (accountNumber.get(i) == useraccountnumber) {
//                    accountfound = i;
//                    break;
//                }
//            }
//            if (accountfound == -1) {
//                System.out.println("Invalid Account number");
//                return;
//
//            }
//            System.out.println("Enter your PIN please: ");
//            int userPin = input.nextInt();
//            if (pin.get(accountfound) == userPin) {
//                System.out.println("=========================");
//                System.out.println("===========ACCOUNT__DETAILS============");
//                System.out.println("========================");
//                System.out.println("OWNER OF THE ACCOUNT " + accountholdername.get(accountfound));
//                System.out.println("CURRENT BANK BALANCE = $" + bankbalance.get(accountfound));
//                System.out.println("ACCOUNT NUMBER " + accountNumber.get(accountfound));
//                System.out.println("ACCOUNT STATUS ACTIVE");
//            }
//            else {
//                System.out.println("wrong pin");
//            }
//        }
//
//
//        }
//        static void transactionHistory(){
//            Scanner input = new Scanner(System.in);
//        if(accountholdername.size()<=0){
//            System.out.println("Create a Account first");
//        }
//        else {
//            System.out.println("Enter your Account Number ");
//            int userinput = input.nextInt();
//            int accountfound = -1;
//            for (int i = 0; i < accountNumber.size(); i++) {
//                if(accountNumber.get(i)==userinput){
//                    accountfound = i;
//                    break;
//                }
//            }
//            if (accountfound == -1){
//                System.out.println("Invalid Account Number");
//            }
//            System.out.println("Enter your PIn");
//            int userPin = input.nextInt();
//            if (pin.get(accountfound) == userPin){
//                for (int i = 0; i < transactionHistory.get(accountfound).size(); i++) {
//                }
//                System.out.println(transactionHistory.get(accountfound));
//
//            }
//            else {
//                System.out.println("WRONG PIN");
//            }
//
//        }
//
//        }
//        static void transferMoney() {
//            Scanner input = new Scanner(System.in);
//            if (accountholdername.size() <= 0) {
//                System.out.println("Make a Account First");
//            } else {
//                System.out.println("Enter Your Account Number");
//                int userInput = input.nextInt();
//                int accountfound = -1;
//                for (int i = 0; i < accountNumber.size(); i++) {
//                    if (accountNumber.get(i) == userInput) {
//                        accountfound = i;
//                    }
//
//                }
//                if (accountfound == -1) {
//                    System.out.println("Wrong Account number");
//                }
//                System.out.println("Enter your Account Pin: ");
//                int userPin = input.nextInt();
//                if(pin.get(accountfound) == userPin) {
//                    System.out.println("Enter the Account in which you have to send Money: ");
//                    int inputgiven = input.nextInt();
//                    int accountgets = -1;
//                    for (int i = 0; i < accountNumber.size(); i++) {
//                        if (accountNumber.get(i) == inputgiven) {
//                            accountgets = i;
//                        }
//
//                    }
//                    if (accountgets == -1) {
//                        System.out.println("Invalid account number");
//                    }
//                    System.out.println("Enter the amount of Money you want to send: ");
//                    int send = input.nextInt();
//                    if (send <= 0) {
//                        System.out.println("This is  not valid");
//                    }
//                    else {
//
//                        if (bankbalance.get(accountfound) > send) {
//                            bankbalance.set(accountgets, bankbalance.get(accountgets) + send);
//                            System.out.println("Money is Successfully sent ");
//                            bankbalance.set(accountfound, bankbalance.get(accountfound) - send);
//                            System.out.println("your current bank balance is: "+ bankbalance.get(accountfound));
//                            transactionHistory.get(accountfound).add("Money Tranfered: $"+ send);
//                        } else {
//                            System.out.println("Not sufficient BankBalance");
//                        }
//
//
//                    }
//
//
//                }
//                else
//                {
//                    System.out.println("Wrong Pin");
//                }
//
//            }
//
//
//            }
//
//        }
//
//
//
//
//
//
