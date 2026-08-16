public class Account {
    private  String accountholdersName ;
     private  double bankBalance;
    private  int accountNumber;
    private  long pin;

    public Account (String accountholdersName, double bankBalance,int accountNumber, long pin){
        this.accountholdersName = accountholdersName;
        this.bankBalance = bankBalance;
        this.accountNumber = accountNumber;
        this.pin = pin;
    }
    public  void deposit(double amount){
        if(amount>0){
            bankBalance = bankBalance+amount;
        }
        else {
            System.out.println("Invalid Input ");
        }

    }
    public boolean withDrawl(double amount ){
        if( amount > 0 && bankBalance>amount){
            bankBalance = bankBalance -amount;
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





}
