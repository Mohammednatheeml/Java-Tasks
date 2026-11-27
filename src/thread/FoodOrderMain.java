package thread;




public class FoodOrderMain {

    public static void main(String[] args) {

        Food food = new Food();

        Customer customer = new Customer(food);

        Chef chef = new Chef(food);

        customer.start();

        chef.start();
    }
}
