package innerClassandCollection;

class Car {

    String carName = "BMW";

    class Engine {
        String engineType = "Petrol";

        void display() {
            System.out.println("Car Name: " + carName);
            System.out.println("Engine Type: " + engineType);
        }
    }
}

