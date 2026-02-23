abstract class Vehicle {
    protected String brand;
    public Vehicle(String brand) {
        this.brand = brand;
    }

    abstract void move();
}
class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }
    void move() {
        System.out.println(brand + " - Xuất xứ nhật bản");
    }
}
class Bicycle extends Vehicle {
    public Bicycle(String brand) {
        super(brand);
    }
    void move() {
        System.out.println(brand + " Xe đạp");
    }
}
public class Bai2    {
    public static void main(String[] args) {

        Vehicle car = new Car("Toyota");
        Vehicle bicycle = new Bicycle("Giant");

        car.move();
        bicycle.move();
    }
}