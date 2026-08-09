import java.util.ArrayList;
import java.util.Scanner;
import java.util.SortedMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static ArrayList<String> accountholdername =new ArrayList<>();
    static ArrayList<Double> bankbalance= new ArrayList<>();
    static ArrayList<Integer>accountNumber =new ArrayList<>() ;
//    static int numberOfAccounts = 0;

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


            System.out.println("Please Enter Your Name");
            accountholdername.add(input.next());


            System.out.println("Enter Your Initial Balance");
            bankbalance.add(input.nextDouble());

            System.out.println("Enter your accountNumber ");
            accountNumber.add(input.nextInt());

            System.out.println("======================");
            System.out.println("Your account is created successfully");
            System.out.println("======================");




        }


    static void depsoitMoney() {
        Scanner input = new Scanner(System.in);


        if (accountholdername.size()<=0) {
            System.out.println("Create An account first ");
        }
        else {
            System.out.println("Give Your Account number");
            int userAccountNumber = input.nextInt();
            int accountfound = -1;
            for (int i = 0; i <accountNumber.size() ; i++) {
                if (accountNumber.get(i) == userAccountNumber) {
                    accountfound = i;
                    break;
                }
            }
            if (accountfound == -1) {
                System.out.println("Invalid Number");
                return;
            }
            System.out.println("Enter the amount of Money you want to Deposit");
            double deposit = input.nextDouble();
            if (deposit <= 0) {
                System.out.println("Invalid Number");
            }
            else {
                deposit = bankbalance.get(accountfound) + deposit;
                bankbalance.set(accountfound, deposit);
//                System.out.println(bankbalance.get(accountfound));
                System.out.println("======YOUR  MONEY IS DEPOSIT SUCCESSFULLY=====");
                System.out.println("Updated bankBalace is = $" + bankbalance.get(accountfound));
            }

        }

    }

    static void withDrawMoney() {

        Scanner input = new Scanner(System.in);
        if (accountholdername.size()<=0) {

            System.out.println("Create an Account First");
        } else {
            System.out.println("Enter Your Account Number");
            int useraccountnumber = input.nextInt();
            int accountfound = -1;
            for (int i = 0; i < accountNumber.size(); i++) {
                if (accountNumber.get(i) == useraccountnumber) {
                    accountfound = i;
                    break;
                }
            }
            if (accountfound == -1) {
                System.out.println("Invalid Account number");
                return;
            }
            System.out.println("Enter the Amount of Money You want to withDraw");
            double withDraw = input.nextDouble();
            if (withDraw <= 0) {
                System.out.println("Invalid Input ");
            } else {
                if (withDraw > bankbalance.get(accountfound)) {
                    System.out.println("Insufficient BankBalance");
                } else {
                    withDraw = bankbalance.get(accountfound) - withDraw;
                    bankbalance.set(accountfound, withDraw);

                    System.out.println("========MONEY WITHDRAWN SUCCESSFULLY==========");
                    System.out.println("Your remaining bankBalance is= $" + bankbalance.get(accountfound));
                    System.out.println("=======================");
                }
            }

        }


    }

    static void checkBankBalance() {

        Scanner input = new Scanner(System.in);
        if (accountholdername.size()<=0) {
            System.out.println("Create a Account First ");
        } else {
            System.out.println("Enter Your Account Number");
            int useraccountnumber = input.nextInt();
            int accountfound = -1;
            for (int i = 0; i <accountNumber.size(); i++) {
                if (accountNumber.get(i) == useraccountnumber) {
                    accountfound = i;
                    break;
                }
            }
            if (accountfound == -1) {
                System.out.println("Invalid Account number");
                return;
            }
            System.out.println("==========================");
            System.out.println("Your Current BankBalance is= $" + bankbalance.get(accountfound));
            System.out.println("===========================");
        }


    }

    static void accountDetails() {
        Scanner input = new Scanner(System.in);

        if (accountholdername.size()<= 0) {
            System.out.println("Create a Account First ");
        } else {
            System.out.println("Enter Your Account Number");
            int useraccountnumber = input.nextInt();
            int accountfound = -1;
            for (int i = 0; i < accountNumber.size(); i++) {
                if (accountNumber.get(i) == useraccountnumber) {
                    accountfound = i;
                    break;
                }
            }
            if (accountfound == -1) {
                System.out.println("Invalid Account number");
                return;

            }
            System.out.println("=========================");
            System.out.println("===========ACCOUNT__DETAILS============");
            System.out.println("========================");
            System.out.println("OWNER OF THE ACCOUNT "+ accountholdername.get(accountfound));
            System.out.println("CURRENT BANK BALANCE = $"+ bankbalance.get(accountfound));
            System.out.println("ACCOUNT NUMBER "+ accountNumber.get(accountfound));
            System.out.println("ACCOUNT STATUS ACTIVE");
        }


    }

}
