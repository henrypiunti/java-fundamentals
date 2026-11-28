public class FourPillarsOop {
    public static void main(String[] args) {
        /* ###### 1. Encapsulation ###### */
        PublicPrivateExample obj = new PublicPrivateExample();
        System.out.println(obj.publicAttribute);
        obj.publicMethod();

        // Compilation error: has private access in PublicPrivateExample
        // System.out.println(obj.privateAttribute);
        // obj.privateMethod();

        /* ###### 2. Abstraction ###### */
        Triangle triangle = new Triangle();
        triangle.draw();

        /* ###### 3. Inheritance ###### */
        Shape square = new Square(20);
        square.size();

        /* ###### 4. Polymorphism ###### */
        Employee[] employees = {new Developer(), new Manager()};

        for (Employee currentEmployee : employees) {
            currentEmployee.work();
        }
    }
}

// Encapsulation
class PublicPrivateExample {
    public String publicAttribute;
    private String privateAttribute;

    public PublicPrivateExample() {
        this.publicAttribute = "Public attribute: accessible outside the class";
        this.privateAttribute = "Private attribute: accessible only inside the class";
    }

    public void publicMethod() {
        System.out.println("Public method: accessible outside the class");
    }

    private void privateMethod() {
        System.out.println("Private method: accessible only inside the class");
    }
}

// Abstraction
class Triangle {
    public void draw() {
        System.out.println("Triangle");
    }
}

// Inheritance
class Shape {
    private int height;
    private int width;

    public Shape(int height, int width) {
        this.height = height;
        this.width = width;
    }

    public void size() {
        System.out.println("Height: " + this.height + ", Width: " + this.width);
    }
}

class Square extends Shape {
    public Square(int side) {
        super(side, side);
    }
}

// Polymorphism
class Employee {
    public void work() {
        System.out.println("Working...");
    }
}

class Developer extends Employee {
    @Override
    public void work() {
        System.out.println("Coding...");
    }
}

class Manager extends Employee {
    @Override
    public void work() {
        System.out.println("Managing...");
    }
}
