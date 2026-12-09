package inventar;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TestVideoGame {

	public static void main(String[] args) {

//		String ispod predstavlja tip kljuca, moze biti i nesto drugo
		HashMap<String, VideoGame> games = new HashMap<String, VideoGame>();

		games.put("G001", new VideoGame("GTA VI", "action", 99.99, 100));
		games.put("G002", new VideoGame("Baldurs Gate 3", "RPG", 69.99, 50));
		games.put("G003", new VideoGame("Europa Universalis IV", "strategy", 49.99, 70));
		games.put("G004", new VideoGame("Elden Ring", "RPG", 159.99, 30));
		games.put("G005", new VideoGame("Call of Duty MW", "action", 65.99, 50));

		search(games);
		System.out.println();
		getMostExpensive(games);
		System.out.println();
		filterByGenre(games);
		System.out.println();
		filterByPrice(games);
		System.out.println();

	}

	public static void search(HashMap<String, VideoGame> games) {
		System.out.print("Try a key; ");
		Scanner sc = new Scanner(System.in);
		String userInput = sc.next();
		if (games.containsKey(userInput)) {
			VideoGame found = games.get(userInput);
			System.out.println(String.format("Game name: %s, game genre: %s", found.getTitle(), found.getGenre()));
		} else {
			System.out.println(String.format("Game with a code %s was not found", userInput));
		}
	}

	public static void getMostExpensive(HashMap<String, VideoGame> games) {
		VideoGame mostExpensive = new VideoGame();
		for (VideoGame g : games.values()) {
			if (g.getPrice() > mostExpensive.getPrice()) {
				mostExpensive = g;
			}
		}

		System.out.println(String.format("The most expensive game is: %s", mostExpensive.getTitle()));
	}

	public static void filterByGenre(HashMap<String, VideoGame> games) {
		System.out.print("Enter genre: ");
		Scanner sc = new Scanner(System.in);
		String targetGenre = sc.next();

		boolean foundAny = false;
		for (Map.Entry<String, VideoGame> g : games.entrySet()) {
			VideoGame game = g.getValue();
			if (game.getGenre().equalsIgnoreCase(targetGenre)) {
				System.out.println(String.format("[%s] %s - Price: %.2f, Stock: %d", g.getKey(), game.getTitle(),
						game.getPrice(), game.getQuantity()));
				foundAny = true;
			}
		}

		if (!foundAny) {
			System.out.println(String.format("No games found for genre: %s", targetGenre));
		}
	}

	public static void filterByPrice(HashMap<String, VideoGame> games) {
		System.out.print("Enter max price: ");
		Scanner sc = new Scanner(System.in);
		double maxPrice = sc.nextDouble();

		boolean foundAny = false;
		for (Map.Entry<String, VideoGame> g : games.entrySet()) {
			VideoGame game = g.getValue();
			if (game.getPrice() <= maxPrice) {
				System.out.println(String.format("[%s] %s - Genre: %s, Price: %.2f", g.getKey(), game.getTitle(),
						game.getGenre(), game.getPrice()));
				foundAny = true;
			}
		}

		if (!foundAny) {
			System.out.println(String.format("No games found with price up to %.2f", maxPrice));
		}
	}

}
