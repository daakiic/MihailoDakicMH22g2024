package zoo;

public class Main {
    public static void main(String[] args) {
        Animal zivotinja = new Animal("Nepoznata", 3, "neutralno");
        Lion lav = new Lion("Simba", 5, "gladan");
        Monkey majmun = new Monkey("Dzordz", 2, "dosadno mu je");

        zivotinja.makeSound();
        zivotinja.eat();
        System.out.println("Raspolozenje: " + zivotinja.getMood());
        System.out.println();

        lav.makeSound();
        lav.eat();
        System.out.println("Raspolozenje: " + lav.getMood());
        System.out.println();

        majmun.makeSound();
        majmun.eat();
        System.out.println("Raspolozenje: " + majmun.getMood());
    }
}