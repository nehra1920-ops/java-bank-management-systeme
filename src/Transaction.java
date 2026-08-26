
import java.time.LocalDateTime;

public class Transaction {
    String type;
    double amount;
    String description;
    LocalDateTime datetime;


    public Transaction(String type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.datetime = LocalDateTime.now();

    }

    @Override
    public String toString() {
        return " =======TRANSACTION====="+"\n"+ "Type: " + type +"\n"+
                ", Amount: $" + amount +"\n"+
                ", Description: " + description +"\n"+

                ", Date/Time: " + datetime;


    }
}
