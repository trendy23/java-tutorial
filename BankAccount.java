public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit (double amount){
        if (amount > 0){
            balance = balance + amount;
        }else{
            System.out.println("Deposit amount must be positive.");
        }
    }
    public void withdraw(double amount){
        if (amount > balance){
            System.out.println("Insufficient funds.");
        } else if (amount <=0){
            System.out.println("Withdrawal amount must be positive.");
        }else{
            balance = balance - amount;
        }
    }
public static void main(String[] args){
    BankAccount acc =  new BankAccount("Amina Bello" , 500.00);
    acc.deposit(200.00);
    acc.withdraw(1000.00);  //rejected:insufficient funds
    System.out.println("Final balance: " +acc.getBalance());
}

    
}
