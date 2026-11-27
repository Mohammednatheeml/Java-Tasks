package thread;




public class Consumer extends Thread {

    Product product;

    Consumer(Product product, String name) {
        this.product = product;
        this.setName(name);
    }

    public void run() {

        product.consume(Thread.currentThread().getName());
    }
}

