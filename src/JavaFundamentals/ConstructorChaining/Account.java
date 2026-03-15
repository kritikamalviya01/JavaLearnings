package JavaFundamentals.ConstructorChaining;

public class Account {

    int accountId;
    double balance;

    Account(int accountId, double balance){
        this.accountId = accountId;
        this.balance = balance;

        System.out.println("Account Constructor Executed");
    }

}
