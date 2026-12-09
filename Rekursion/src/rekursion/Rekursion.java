package rekursion;

public class Rekursion {

	public static void main(String[] args) {
		int nummer = 55;
		System.out.println("Ergebnis: " + summe(nummer));

	}

	public static int summe(int n) {
		if(n == 0) {
			return 0;
		}
		else {
			return n+summe(n-1);
		}
	}
	
	
}
