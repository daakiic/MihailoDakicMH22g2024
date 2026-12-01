package zoo;

public class Lion extends Animal {

    public Lion(String name, int age, String mood) {
        super(name, age, mood);
    }

    @Override
    public void eat() {
        this.mood = "pun energije";
        System.out.println("Lav " + name + " jede meso. Raspolozenje: " + mood);
    }

    @Override
    public void makeSound() {
        System.out.println("Lav " + name + " riče: ROAAAR!");
    }
}