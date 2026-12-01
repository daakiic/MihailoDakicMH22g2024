package zarada;

public class Intern extends Employee {

	public Intern(String name, double baseSalary) {
		super(name, baseSalary);
	}

	@Override
	public double calculateSalary() {
		double internBase = baseSalary * 0.60;
		double porez = internBase * 0.10;
		return internBase - porez;
	}
}