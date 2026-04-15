package Lab1;

public class Sedan extends Vehicle implements Automobile {

    public Sedan(String model, int speed) {
        super(model, speed);
    }

    @Override
    public void accelerate() {
        speed += 10;
        System.out.println("Sedan is accelerating to " + speed + " km/h.");
    }

    public void accelerate(int increment) {
        this.speed += increment; 
        System.out.println("Sedan is accelerating to " + speed + " km/h with increment of " + increment + " km/h.");
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Sedan is stopped.");
    }

    @Override
    public void gas() {
        System.out.println("Sedan is using gas.");
    }

    @Override
    public void brake() {
        speed -= 10;
        if (speed < 0) speed = 0;
        System.out.println("Sedan is braking to " + speed + " km/h.");
    }

    @Override
    public void honk() {
        System.out.println("Sedan is honking: Beep beep!");
    }

    @Override
    public void turn(String direction) {
        System.out.println("Sedan is turning " + direction + ".");
    }
    
}
