package Lab1;

public class Main {
    public static void main(String[] args) {

        Sedan sedan = new Sedan("Lexus", 0);

        // Method overloading example
        sedan.accelerate();

        //Method overloading example
        sedan.accelerate(25);

        sedan.honk();
        sedan.turn("left");
        sedan.gas();
        sedan.stop();

        sedan.displayInfo();
    }
}
