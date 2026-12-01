package zarada;

public class Developer extends Employee {

	public Developer(String name, double baseSalary) {
		super(name, baseSalary);
	}

	@Override
	public double calculateSalary() {
		double salaryWithBonus = baseSalary * 1.20;
		double porez = salaryWithBonus * 0.10;
		double doprinos = salaryWithBonus * 0.20;
		return salaryWithBonus - porez - doprinos;
	}
}