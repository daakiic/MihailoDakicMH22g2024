package inventar;

public class VideoGame {

	private String title;
	private String genre;
	private double price;
	private int quantity;

	public VideoGame() {

	}

	public VideoGame(String title, String genre, double price, int quantity) {
		super();
		this.title = title;
		this.genre = genre;
		this.price = price;
		this.quantity = quantity;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

}
