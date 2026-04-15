package Lab1;

public class Motorcycle extends Vehicle {

    public Motorcycle(String model, int speed) {
        super(model, speed);
    }

    @Override
    public void accelerate() {
        speed += 10;
        System.out.println("Motorcycle is accelerating to " + speed + " km/h.");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Motorcycle is stopped.");
    }

    @Override
    public void gas() {
        System.out.println("Motorcycle is using gas.");
    }
    
}
