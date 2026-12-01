package rpgArena;

public class Archer extends Character {

	public Archer(String name) {
		super(name, 40, 10);
	}

	@Override
	public void retaliate(Character attacker) {
		performRetaliate(attacker, 0.70);
	}
}