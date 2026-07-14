package practice;

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car();

        myCar.accelerate();
        myCar.printStatus();
        System.out.println();

        myCar.accelerate(20);
        myCar.printStatus();
        System.out.println();

        myCar.accelerate(20,1);
        myCar.printStatus();
    }
}
