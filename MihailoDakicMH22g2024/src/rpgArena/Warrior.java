package rpgArena;

public class Warrior extends Character {

	public Warrior(String name) {
		super(name, 50, 8);
	}

	@Override
	public void attack(Character defender) {
		performAttack(defender, 0.85);
	}

	@Override
	public void takeDamage(int damage) {
		int reducedDamage = (int) Math.round(damage * 0.80);
		System.out.print("(Oklop blokira deo štete) ");
		super.takeDamage(reducedDamage);
	}
}