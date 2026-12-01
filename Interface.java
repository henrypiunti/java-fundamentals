public class Interface {
    public static void main(String[] args) {
        // Variable typed by the Car interface (not by Sedan)
        Car myCar = new Sedan();

        Driver driver = new Driver();
        driver.testDrive(myCar);
        driver.testDrive(new SportsCar());
    }
}

interface Car {
    void accelerate();

    void brake();
}

class Sedan implements Car {
    @Override
    public void accelerate() {
        System.out.println("Sedan accelerating...");
    }

    @Override
    public void brake() {
        System.out.println("Sedan braking...");
    }
}

class SportsCar implements Car {
    @Override
    public void accelerate() {
        System.out.println("SportsCar accelerating...");
    }

    @Override
    public void brake() {
        System.out.println("SportsCar braking...");
    }
}

class Driver {
    // Parameter typed by the Car interface: accepts Sedan, SportsCar or any other Car
    public void testDrive(Car car) {
        car.accelerate();
        car.brake();
    }
}
