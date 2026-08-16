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

    public void transferMoney(int senderAccountNumber, int reciverAccountNumber, double amount) {
        Account sender = findAccount(senderAccountNumber);
        Account reciver = findAccount(reciverAccountNumber);
        if(sender==null || reciver == null){
            System.out.println("Invalid AccountNumber ");

        }
        else {
            boolean successful = sender.withDrawl(amount);
            if(successful){
                reciver.deposit(amount);
                System.out.println("Transfer successful");
            }
            else {
                System.out.println("Transfer Fail");
            }
        }


    }
}


