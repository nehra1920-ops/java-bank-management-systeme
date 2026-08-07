import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static String accountholdername;
    static double bankbalance;
    static boolean accountcreated;

    public static void main(String[] args) {
        mainMenu();

    }
    static void mainMenu(){
        boolean running = true;
        while(running) {


            System.out.println("-----BANK MANAGEMENT SYSTEM-----");
            System.out.println("1.Create Account ");
            System.out.println("2.Depsoit Money");
            System.out.println("3.Withdraw Money");
            System.out.println("4.Check Your BankBalance");
            System.out.println("5.Check Account Details");
            System.out.println("6.EXIT");
            Scanner input = new Scanner(System.in);
            System.out.println("Please Select Your Choice");
            int options = input.nextInt();

            switch (options) {
                case 1 -> createAccount();
                case 2 -> depsoitMoney();
                case 3 -> withDrawMoney();
                case 4 -> checkBankBalance();
                case 5 -> accountDetails();
                case 6 ->{
                    System.out.println("Thanks for  using our system !");
                    running = false;
                }
                default -> System.out.println("Invalid Option");

            }
        }

    }
    static void createAccount(){
        Scanner input = new Scanner(System.in);
        if(accountcreated){
            System.out.println("account already exists");
            return;
        }

        System.out.println("Please Enter Your Name");
        accountholdername = input.next();
        System.out.println("Enter Your Initial Balance");
        bankbalance = input.nextDouble();
        accountcreated = true;
        System.out.println("======================");
        System.out.println("Your account is created successfully");
        System.out.println("======================");

    }
    static void depsoitMoney(){
        Scanner input = new Scanner(System.in);
        if (!accountcreated){
            System.out.println("Please create an account first");
        }
        else {
            System.out.println("Enter the amount of money you  want to depsoit");

            double deposite = input.nextDouble();
            if (deposite < 0) {
                System.out.println("Invalid Amount");
            } else {
                System.out.println("===================");
                bankbalance = bankbalance + deposite;
                System.out.println("Your bank balance is updated successfully");
                System.out.println("===================");
            }
        }

    }
    static void withDrawMoney(){
        Scanner input = new Scanner(System.in);
        if(!accountcreated){
            System.out.println("Create an account first");
        }
        else {
            System.out.println("Enter the amount of money you want to withdraw");
            double withdraw = input.nextDouble();
            if(withdraw<=0){
                System.out.println("Invalid Amount");
            }
            else {
                if (withdraw <= bankbalance) {
                    System.out.println("===================");
                    bankbalance = bankbalance - withdraw;
                    System.out.println("Withdrawal successful.");
                    System.out.println("your current BanBalance = $" + bankbalance);
                    System.out.println("=====================");
                } else {
                    System.out.println("Insufficient BankBalance");
                }
            }
        }

    }
    static void checkBankBalance(){
        if(!accountcreated){
            System.out.println("Please create an  account first");
        }
        else {
            System.out.println("======================");
            System.out.println("current Balance = $"+bankbalance);
            System.out.println("======================");
        }

    }
    static void accountDetails(){
        if(!accountcreated){
            System.out.println("create an account first");
        }
        else {
            System.out.println("=================");
            System.out.println("ACCOUNT DETAILS");
            System.out.println("--==============--");
            System.out.println("Account Owner Name: "+accountholdername);
            System.out.println("Current BankBalance: "+ bankbalance);
            System.out.println("Account status ACTIVE");
            System.out.println("--===============--");
        }

    }


}