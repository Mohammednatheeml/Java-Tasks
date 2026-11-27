package thread;


public class Product {

    int productCount = 0;

    synchronized void produce() {

        productCount++;

        System.out.println("Producer produced a product.");
        System.out.println("Available Products: " + productCount);

        // Wake up one waiting consumer
        notify();
    }

    synchronized void consume(String name) {

        while (productCount == 0) {

            System.out.println(name + " is waiting for product...");

            try {
                wait();
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        productCount--;

        System.out.println(name + " consumed a product.");
        System.out.println("Remaining Products: " + productCount);
    }

    synchronized void notifyAllConsumers() {

        System.out.println("\nProducer notifies all waiting consumers.");

        notifyAll();
    }
    

synchronized void produceMultiple() {

    productCount = productCount + 2;

    System.out.println("\nProducer produced two products.");
    System.out.println("Available Products: " + productCount);

    // Wake up all waiting consumers
    notifyAll();
}

}

