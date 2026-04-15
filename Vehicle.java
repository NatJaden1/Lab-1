package Lab1;

abstract class Vehicle {
    protected String model;
    protected int speed;

    public Vehicle( String model, int speed) {
        this.model = model;
        this.speed = 0;
    }

    public abstract void accelerate();    
    public abstract void stop();
    public abstract void gas();

    public void displayInfo() {
        System.out.println("Model: " + model);
        System.out.println("Speed: " + speed);
    }
}