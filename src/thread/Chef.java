package thread;


public class Chef extends Thread {

    Food food;

    Chef(Food food) {
        this.food = food;
    }

    public void run() {

        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        food.prepareFood();
    }
}

