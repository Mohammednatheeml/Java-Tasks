package thread;



public class BankMain {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        WithdrawThread t1 = new WithdrawThread(account, 4000, "Thread 1");

        WithdrawThread t2 = new WithdrawThread(account, 4000, "Thread 2");

        t1.start();
        t2.start();
    }
}

