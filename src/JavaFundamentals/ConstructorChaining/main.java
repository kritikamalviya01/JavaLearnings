package JavaFundamentals.ConstructorChaining;

public class main {
    public static void main(String[] args) {
        User user = new User();

        SavingAccount savingAccount = new SavingAccount(111, 12000, 12);
    }
}
