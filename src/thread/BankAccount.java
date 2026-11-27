package thread;

public class BankAccount {

    int balance = 5000;

    synchronized void withdraw(int amount) {

        System.out.println(Thread.currentThread().getName() + " is trying to withdraw ₹" + amount);

        if (balance >= amount) {

            System.out.println("Withdrawal in progress...");

            balance = balance - amount;

            System.out.println(Thread.currentThread().getName() + " successfully withdrawn ₹" + amount);

            System.out.println("Remaining Balance: ₹" + balance);
        }
        else {
            System.out.println(Thread.currentThread().getName() + " - Insufficient Balance!");
        }
    }
}