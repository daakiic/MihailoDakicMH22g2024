package zarada;

public class Manager extends Employee {

    public Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        double salaryWithBonus = baseSalary + 30000;
        double porez = salaryWithBonus * 0.10;
        double doprinos = salaryWithBonus * 0.20;
        return salaryWithBonus - porez - doprinos;
    }
}