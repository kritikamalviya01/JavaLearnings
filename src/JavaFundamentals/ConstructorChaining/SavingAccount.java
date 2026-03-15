package JavaFundamentals.ConstructorChaining;

public class SavingAccount extends Account{

    double interestRate;

    SavingAccount(int accountId, double balance, double interestRate){
        super(accountId,balance);
        this.interestRate = interestRate;

        System.out.println("Saving Account Constructor Invoked");

    }
}
