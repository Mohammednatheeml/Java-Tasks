package thread;


public class ThreadLifeCycle {

    public static void main(String[] args) throws InterruptedException {

        OrderThread t1 = new OrderThread();

        // NEW State
        System.out.println("Thread State: " + t1.getState());

        // RUNNABLE State
        t1.start();

        // Wait until the thread enters sleep
        Thread.sleep(100);

        // TIMED_WAITING State
        System.out.println("Thread State: " + t1.getState());

        // Wait for thread completion
        t1.join();

        // TERMINATED State
        System.out.println("Thread State: " + t1.getState());
    }
}

