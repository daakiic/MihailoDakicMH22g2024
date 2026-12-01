package zoo;

public class Animal {
    protected String name;
    protected int age;
    protected String mood;

    public Animal(String name, int age, String mood) {
        this.name = name;
        this.age = age;
        this.mood = mood;
    }

    public void eat() {
        this.mood = "zadovoljno";
        System.out.println(name + " jede. Novo raspolozenje: " + mood);
    }

    public void makeSound() {
        System.out.println("zivotinja proizvodi zvuk");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getMood() {
        return mood;
    }
}