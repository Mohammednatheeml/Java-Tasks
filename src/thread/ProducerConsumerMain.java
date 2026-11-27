package thread;

public class ProducerConsumerMain {

    public static void main(String[] args) {

        Product product = new Product();

        Producer p = new Producer(product);

        Consumer c1 = new Consumer(product, "Consumer 1");
        Consumer c2 = new Consumer(product, "Consumer 2");
        Consumer c3 = new Consumer(product, "Consumer 3");

        // Start consumer threads
        c1.start();
        c2.start();
        c3.start();

        // Start producer thread
        p.start();
    }
}
