import java.util.Scanner;

public class VehicleApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of tyres (integer): ");
        int tyres = scanner.nextInt();
        scanner.close();

        Vehicle v;

        switch (tyres) {
            case 2:
                v = new Bike();
                break;
            case 4:
                v = new Car();
                break;
            default:
                v = new Vehicle();
                break;
        }

        v.display();
    }
}

class Vehicle {
    public void display() {
        System.out.println("This is a Vehicle");
    }
}

class Car extends Vehicle {
    @Override
    public void display() {
        System.out.println("This is a Car");
    }
}

class Bike extends Vehicle {
    @Override
    public void display() {
        System.out.println("This is a Bike");
    }
}
