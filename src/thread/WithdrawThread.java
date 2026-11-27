package thread;




public class WithdrawThread extends Thread {

    BankAccount account;
    int amount;

    WithdrawThread(BankAccount account, int amount, String name) {

        this.account = account;
        this.amount = amount;
        this.setName(name);
    }

    public void run() {

        account.withdraw(amount);
    }
}
