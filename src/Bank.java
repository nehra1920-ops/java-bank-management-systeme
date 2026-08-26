import java.util.ArrayList;



public class Bank {
    private ArrayList<Account> accounts;


    public Bank() {
        accounts = new ArrayList<>();
    }

    public void createAccount(String accountHoldersName, double bankBalance, int accountNumber, long pin) {
        Account accountObj = new Account(accountHoldersName, bankBalance, accountNumber, pin);
        accounts.add(accountObj);
    }

    public Account findAccount(int accountNumber) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber() == accountNumber) {
                return accounts.get(i);
            }
        }
        return null;
    }

    public void transferMoney(int senderAccountNumber, int receiverAccountNumber, double amount) {
        Account sender = findAccount(senderAccountNumber);
        Account receiver = findAccount(receiverAccountNumber);
        if(sender==null || receiver == null){
            System.out.println("Invalid AccountNumber ");

        }
        else {
            boolean successful = sender.withDrawl(amount);
            if(successful){
                receiver.deposit(amount);
                System.out.println("Transfer successful");
                Transaction transactionobj3 = new Transaction("Transfer", amount, "Money Transfer'ed");



            }
            else {
                System.out.println("Transfer Fail");
            }
        }


    }
    public void transactionHistory(int accountNumber){
        Account account = findAccount(accountNumber);

        if(account== null){
            System.out.println("invalid accountNumber");
        }
        else {
            ArrayList<Transaction> history = account.getTransactionHistory();
            for (int i = 0; i < history.size(); i++) {
               Transaction transaction  = history.get(i);
                System.out.println(transaction);

            }


        }

    }
    public boolean  authentification(int accountNumber,long pin){
        Account userAccount = findAccount(accountNumber);

        if(userAccount==null){
            return false;
        }
        else {
            boolean successful = userAccount.verifyPin(pin);
            if(successful){
                System.out.println("Authentification pass");
                return true;
            }
            else {
                System.out.println("Authentification fail");
                return false;
            }

        }

    }
}


