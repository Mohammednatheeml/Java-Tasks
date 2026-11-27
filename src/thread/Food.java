package thread;



public class Food {

    boolean isReady = false;

    synchronized void collectFood() {

        System.out.println("Customer is waiting for food...");

        try {

            while (!isReady) {
                wait();
            }

        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Customer received the food!");
    }

    synchronized void prepareFood() {

        System.out.println("Chef is preparing the food...");

        isReady = true;

        System.out.println("Chef has prepared the food.");

        notify();
    }
}

