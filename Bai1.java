interface Shape {
    double getArea();
    double getPerimeter();
}

class Circle implements Shape {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle implements Shape {
    double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }
}

public class Bai1 {
    public static void main(String[] args) {
        Shape hinhTron = new Circle(5);
        Shape hinhChuNhat = new Rectangle(4, 6);

        System.out.println(hinhTron.getArea());
        System.out.println(hinhChuNhat.getArea());
    }
}