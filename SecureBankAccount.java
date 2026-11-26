public class SecureBankAccount {
   private String accountNumber;
   private double balance;
   public SecureBankAccount(String accountNumber, double initialBalance) {
    this.accountNumber = accountNumber;
    //add validation for balance
    if (initialBalance >= 0) {
        this.balance = initialBalance;
    }
    else {
        this.balance = 0;
        System.err.println("Initial balance cannot be negative. Set to 0.");
    }
   } 

   //Get for balance (allows reading the balance)
   public double getBalance() {
    return balance;
   }

   //getter for account number
   public String getAccountNumber() {
    return accountNumber;
   }

   //method to deposit (allows adding money to the account)
   public void deposit(double amount) {
    if (amount > 0) {
        balance += amount;
    } else {
        System.err.println("Deposit amount should be positive.");
    }
   }
   //method to withdraw (allow controlled modification of the balance)
   public boolean withdraw(double amount) {
    if (amount > 0 && amount <= balance) {
        balance -= amount;
        return true;// success
    } else {
        System.err.println("withdraw failed: Invalid amount or insufficient funds.");
        return false;//failure
    }
   }

}