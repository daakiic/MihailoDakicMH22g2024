package rpgArena;

public class Main {
	public static void main(String[] args) {
		Character borac1 = new Warrior("Miloš");
		Character borac2 = new Mage("Rastko");

		System.out.println("=== POČETAK BORBE ===");
		System.out.println(borac1.getName() + " (HP: " + borac1.getHealth() + ") VS " + borac2.getName() + " (HP: "
				+ borac2.getHealth() + ")\n");

		int runda = 1;
		while (borac1.isAlive() && borac2.isAlive()) {
			System.out.println("--- Runda " + runda + " ---");

			borac1.attack(borac2);
			if (borac2.isAlive()) {
				System.out.println();
				borac2.attack(borac1);
			}

			System.out.println();
			runda++;
		}

		System.out.println("=== KRAJ BORBE ===");
		if (borac1.isAlive()) {
			System.out.println("Pobednik je: " + borac1.getName() + "!");
		} else {
			System.out.println("Pobednik je: " + borac2.getName() + "!");
		}
	}
}