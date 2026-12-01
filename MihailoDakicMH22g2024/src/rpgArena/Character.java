package rpgArena;

public class Character {
	private String name;
	private int health;
	private int baseDmg;

	public Character(String name, int health, int baseDmg) {
		this.name = name;
		this.health = health;
		this.baseDmg = baseDmg;
	}

	protected void performAttack(Character defender, double hitChance) {
		if (Math.random() < hitChance) {
			System.out.println(this.name + " uspešno napada " + defender.getName() + "!");
			defender.takeDamage(this.baseDmg);
		} else {
			System.out.println(this.name + " je promašio napad na " + defender.getName() + ".");
		}
		defender.retaliate(this);
	}

	protected void performRetaliate(Character attacker, double retaliateChance) {
		if (this.isAlive()) {
			if (Math.random() < retaliateChance) {
				System.out.println(this.name + " uzvraća kontraudarac na " + attacker.getName() + "!");
				attacker.takeDamage(this.baseDmg);
			} else {
				System.out.println(this.name + " je pokušao kontraudarac, ali je promašio.");
			}
		}
	}

	public void attack(Character defender) {
		performAttack(defender, 0.75);
	}

	public void retaliate(Character attacker) {
		performRetaliate(attacker, 0.60);
	}

	public void takeDamage(int damage) {
		this.health -= damage;
		if (this.health < 0) {
			this.health = 0;
		}
		System.out.println(this.name + " prima " + damage + " štete. Preostalo zdravlje: " + this.health);
	}

	public boolean isAlive() {
		return this.health > 0;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public int getBaseDmg() {
		return baseDmg;
	}

	public void setBaseDmg(int baseDmg) {
		this.baseDmg = baseDmg;
	}
}