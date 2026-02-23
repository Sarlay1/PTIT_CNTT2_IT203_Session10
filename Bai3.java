abstract class Animal {
    protected String name;
    public Animal(String name) {
        this.name = name;
    }
}
interface Swimmable {
    void swim();
}

interface Flyable {
    void fly();
}
class Duck extends Animal implements Swimmable, Flyable {
    public Duck(String name) {
        super(name);
    }
    public void swim() {
        System.out.println(name + " bơi");
    }
    public void fly() {
        System.out.println(name + "bay");
    }
}
class Fish extends Animal implements Swimmable {
    public Fish(String name) {
        super(name);
    }
    public void swim() {
        System.out.println(name + " bơi");
    }
}
public class Bai3 {
    public static void main(String[] args) {

        Duck duck = new Duck("Vịt ");
        Fish fish = new Fish("Cá ");

        duck.swim();
        duck.fly();

        fish.swim();
    }
}