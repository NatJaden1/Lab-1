package Lab1;

public class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String model, int speed) {
        super(model, speed);
    }

    @Override
    public void accelerate() {
        speed += 20;
        System.out.println("SportsCar is accelerating to " + speed + " km/h.");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("SportsCar is stopped.");
    }

    @Override
    public void gas() {
        System.out.println("SportsCar is using gas.");
    }

    @Override
    public void brake() {
        speed -= 20;
        if (speed < 0) speed = 0;
        System.out.println("SportsCar is braking to " + speed + " km/h.");
    }

    @Override
    public void honk() {
        System.out.println("SportsCar is honking: Beep Beep!");
    }

    @Override
    public void turn(String direction) {
        System.out.println("SportsCar is turning " + direction + ".");
    }
    
}
