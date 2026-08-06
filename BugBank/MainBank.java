package BugBank; 
class BankAccount {

    private String ownerName;
    private double balance;
    private static double interestRate = 0.05;
    private static int totalAccounts = 0;
    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        totalAccounts++;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
    public String getOwnerName() {
        return ownerName;
    }
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    public double getBalance() {
        return balance;
    }
    public static double getInterestRate() {
        return interestRate;
    }
    public static void updateInterestRate(double newRate) {
        interestRate = newRate;
    }
    public static int getTotalAccounts() {
        return totalAccounts;
    }
}
public class MainBank {

    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount("Alice");
        BankAccount acc2 = new BankAccount("Bob");
        System.out.println("=== KIỂM TRA SỐ DƯ ===");
        acc1.deposit(1000);
        acc2.deposit(500);
        System.out.println(
            acc1.getOwnerName() 
            + " balance: " 
            + acc1.getBalance()
        );
        System.out.println(
            acc2.getOwnerName()
            + " balance: "
            + acc2.getBalance()
        );
        System.out.println("\n=== KIỂM TRA LÃI SUẤT ===");
        System.out.println(
            "Lãi suất ban đầu: "
            + BankAccount.getInterestRate()
        );
        BankAccount.updateInterestRate(0.07);
        System.out.println(
            "Alice rate: "
            + BankAccount.getInterestRate()
        );
        System.out.println(
            "Bob rate: "
            + BankAccount.getInterestRate()
        );
        System.out.println("\n=== KIỂM TRA TỔNG TÀI KHOẢN ===");
        System.out.println(
            "Total accounts: "
            + BankAccount.getTotalAccounts()
        );
    }
}