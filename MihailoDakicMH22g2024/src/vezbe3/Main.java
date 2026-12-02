package vezbe3;

public class Main {

	public static void main(String[] args) {
//		1. zadatak

//		int[] brojevi = new int[5];
		/*
		 * int[] brojevi = { 4, 5, 6, 7, 8 };
		 * 
		 * int i = brojevi.length - 1; for (; i >= 0; i--) {
		 * System.out.println(brojevi[i]); }
		 */

//		2. zadatak

		int[] niz = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		int i = niz.length - 1;

		for (; i >= 0; i--) {
			niz[i] *= 5;
			System.out.println(niz[i]);
		}

	}

}
