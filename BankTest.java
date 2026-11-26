public class BankTest {
    public static void main (String[] args) {
        SecureBankAccount acc = new SecureBankAccount("12345", 1000);

        acc.deposit(500);
        System.out.println("Balance: " + acc.getBalance());

        System.out.println("withdraw 2000: " + acc.withdraw(2000));
        System.out.println("balance: " + acc.getBalance());

        System.out.println("withdraw 5000: " + acc.withdraw(5000));
    }
}