public class bai2 {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
    }

    public void displayInfo() {
        System.out.println(accountNumber + " - " + ownerName + " - Balance: " + balance);
    }

    public bai2(String acc, String owner, double balance) {
        this.accountNumber = acc;
        this.ownerName = owner;
        this.balance = balance;
    }
}
