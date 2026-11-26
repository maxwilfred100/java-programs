public class BankAccount {
    private String accountHolder;
    private double balance;
    //constructor ya salio la kuanzia
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    //constructer ya bila salio
    public BankAccount(String accountHolder) {
        this(accountHolder, 0.0);
    }

    public void deposit (double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount. Please enter a positive value.");
            return;
        }
        balance += amount;
        System.out.println(accountHolder + " deposited: " + amount);
    }
        public void withdraw (double amount) {
        if (amount <= 0) {
        System.out.println("invalid withdraw");
    }   else if (amount > balance) {
        System.out.println("insufficient funds" + amount);
    }   else {
        balance -= amount;
        System.out.println (accountHolder + " withdrew: " + amount);}
        }
        public void printStatement() {
            System.out.println("statement");
            System.out.println("Account owner: " + accountHolder);
            System.out.println("Current balance: " + balance);
            System.out.println("Thank you for banking with us!");
        }
        public static void main(String[] args) {
            BankAccount acc1 = new BankAccount("John Doe", 50000);
            acc1.printStatement();
            BankAccount acc2 = new BankAccount("juma ally");
            acc2.deposit(0.0);//hana kitu
            acc2.printStatement();

            acc1.deposit(20000);
            acc1.withdraw(30000);
            acc1.withdraw(100000);//hii itakataliwa
            acc1.printStatement();

            acc2.deposit(15000);
            acc2.withdraw(5000);
            acc2.printStatement();

        }
}
