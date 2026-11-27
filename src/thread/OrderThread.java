
package thread;

public class OrderThread extends Thread {

    public void run() {

        System.out.println("Order processing started...");

        try {
            System.out.println("Order is sleeping for 2 seconds...");
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Order processing completed.");
    }
}
