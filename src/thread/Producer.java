package thread;



public class Producer extends Thread {

    Product product;

    Producer(Product product) {
        this.product = product;
    }

    public void run() {

        try {
            // Give consumers time to start waiting
            Thread.sleep(2000);

            // Produce one product and notify one consumer
            product.produce();

            Thread.sleep(1000);

            // Produce two products and notify all consumers
            product.produceMultiple();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

