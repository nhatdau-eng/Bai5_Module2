package staticproperty;

public class Main {
    public static void main(String[] args) {
        Car  car1 = new Car("Poscher ", "Lambogi");
        System.out.print(Car.numberOfCars);
        Car  car2 = new Car(" matric ", " ron");
        System.out.print(Car.numberOfCars);

    }
}
