package zarada;

public class Main {
	public static void main(String[] args) {
		Employee zaposleni = new Employee("Marko Markovic", 120000);
		Developer programer = new Developer("Jelena Petrovic", 120000);
		Manager menadzer = new Manager("Nikola Jovanovic", 120000);
		Intern praktikant = new Intern("Ana Nikolic", 120000);

		System.out.println("Zaposleni: " + zaposleni.getName() + " | Plata: " + zaposleni.calculateSalary());
		System.out.println("Programer: " + programer.getName() + " | Plata: " + programer.calculateSalary());
		System.out.println("Menadzer: " + menadzer.getName() + " | Plata: " + menadzer.calculateSalary());
		System.out.println("Praktikant: " + praktikant.getName() + " | Plata: " + praktikant.calculateSalary());
	}
}