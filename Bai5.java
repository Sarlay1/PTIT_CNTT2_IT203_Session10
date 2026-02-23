abstract class Employee {
    protected String name;
    protected double baseSalary;
    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    abstract double calculateSalary();
}
interface BonusCalculator {
    double getBonus();
}
class OfficeStaff extends Employee {

    public OfficeStaff(String name, double baseSalary) {
        super(name, baseSalary);
    }

    public double calculateSalary() {
        return baseSalary;
    }
}
class Manager extends Employee implements BonusCalculator {

    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public double calculateSalary() {
        return baseSalary + getBonus();
    }
}
public class Bai5 {
    public static void main(String[] args) {

        Employee staff = new OfficeStaff("An", 8000);
        Employee manager = new Manager("Bình", 15000, 5000);

        System.out.println("Nhân viên văn phòng: " + staff.name +
                " Lương: " + staff.calculateSalary());

        System.out.println("Quản lý: " + manager.name +
                " Lương: " + manager.calculateSalary());
    }
}