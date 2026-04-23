// ❌ BROKEN — Race condition on balance
public class BankAccount {
    private double balance = 1000.0;

    public void withdraw(double amount) {
        if (balance >= amount) {         // Thread A reads: 1000 ✓
                                         // Thread B reads: 1000 ✓ (simultaneously!)
            balance -= amount;           // Thread A writes: 500
                                         // Thread B writes: 500 (overwrites A!)
            System.out.println("Withdrawn: " + amount +
                " | Balance: " + balance);
        }
    }
}

// Simulate race condition
public class RaceConditionDemo {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        // Both threads try to withdraw ₹700 from ₹1000 account
        Thread t1 = new Thread(() -> account.withdraw(700));
        Thread t2 = new Thread(() -> account.withdraw(700));

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        // 💥 Both withdrawals may succeed! Balance goes negative!
    }
}