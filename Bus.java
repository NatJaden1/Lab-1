package Lab1;

public class Bus extends Vehicle {

    public Bus(String model, int speed) {
        super(model, speed);
    }

    @Override
    public void accelerate() {
        speed += 10;
        System.out.println("Bus is accelerating to " + speed + " km/h.");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Bus is stopped.");
    }

    @Override
    public void gas() {
        System.out.println("Bus is using gas.");
    }

    
}
