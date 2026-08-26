
import java.util.ArrayList;

public class Account {
    private  String accountholdersName ;
    private  double bankBalance;
    private  int accountNumber;
    private  long pin;
    private ArrayList<Transaction> transactionHistory;

    public Account (String accountholdersName, double bankBalance,int accountNumber, long pin){
        this.accountholdersName = accountholdersName;
        this.bankBalance = bankBalance;
        this.accountNumber = accountNumber;
        this.pin = pin;
        transactionHistory =new ArrayList<>();

    }
    public  void deposit(double amount){

        if(amount>0){
            bankBalance = bankBalance+amount;

            System.out.println("Deposit successful");


            Transaction transactionobj1 = new Transaction("Depsoit", amount, "Money Depsoited ");
            transactionHistory.add(transactionobj1);

        }
        else {
            System.out.println("Invalid Input ");
        }

    }
    public boolean withDrawl(double amount1 ){
        if( amount1 > 0 && bankBalance>amount1){
            bankBalance = bankBalance -amount1;
            System.out.println("WithDrawl successful");
            Transaction transactionobj2 = new Transaction("withDrawl", amount1, "Money WithDrawl");
            transactionHistory.add(transactionobj2);
            return true;



        }
        else {
            System.out.println("Insufficient bankBalance");
        }
        return false;


    }

    public double checkBalance(){
        return bankBalance;
    }
    public int getAccountNumber(){
        return accountNumber;
    }

    public ArrayList<Transaction> getTransactionHistory() {
        return transactionHistory;
    }
    public boolean verifyPin(long input ){
        if(input==this.pin) {
        return true;
        }
        return false;
    }
}
