package zoo;

public class Monkey extends Animal {

    public Monkey(String name, int age, String mood) {
        super(name, age, mood);
    }

    @Override
    public void eat() {
        this.mood = "razigran";
        System.out.println("Majmun " + name + " jede banane. Raspolozenje: " + mood);
    }

    @Override
    public void makeSound() {
        System.out.println("Majmun " + name + " se oglasava: U-u-a-a!");
    }
}