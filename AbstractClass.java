public class AbstractClass {
    public static void main(String[] args) {
        Automobile automobile = new Automobile("Toyota", "Corolla");
        Motorcycle motorcycle = new Motorcycle("Honda", "CB 500");

        automobile.start();
        motorcycle.start();

        automobile.stop();
        motorcycle.stop();
    }
}

abstract class Vehicle {
    protected String brand;
    protected String model;

    public Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public abstract void start();

    public void stop() {
        System.out.println("Vehicle stopped.");
    }
}

class Automobile extends Vehicle {
    public Automobile(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void start() {
        System.out.println("Automobile engine started.");
    }
}

class Motorcycle extends Vehicle {
    public Motorcycle(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void start() {
        System.out.println("Motorcycle engine started.");
    }
}
