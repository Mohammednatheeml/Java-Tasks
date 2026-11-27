package thread;



public class Customer extends Thread {

    Food food;

    Customer(Food food) {
        this.food = food;
    }

    public void run() {
        food.collectFood();
    }
}

