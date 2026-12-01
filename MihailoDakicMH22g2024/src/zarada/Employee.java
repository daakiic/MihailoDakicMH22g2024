package zarada;

public class Employee {
	protected String name;
	protected double baseSalary;

	public Employee(String name, double baseSalary) {
		this.name = name;
		this.baseSalary = baseSalary;
	}

	public double calculateSalary() {
		double porez = baseSalary * 0.10;
		double doprinos = baseSalary * 0.20;
		return baseSalary - porez - doprinos;
	}

	public String getName() {
		return name;
	}

	public double getBaseSalary() {
		return baseSalary;
	}
}