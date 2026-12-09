package rekursion;

public class Rekursion {

	public static void main(String[] args) {
		int nummer = 1;
		System.out.println("Ergebnis (Addition): " + summe(nummer));
		System.out.println("Fibonacci Reihe bis 9:");
		for(int i = 0; i<9;i++) {
			
	
		System.out.println(fibonacci(i));
		}
		
	}

	public static int summe(int n) {
		if(n == 0) {
			return 0;
		}
		else {
			return n+summe(n-1);
		}
	}
	
public static int fibonacci(int n) {
		if(n==0 || n==1) {
			return 1;
		}
		
		else {
			
			return fibonacci(n-1)+fibonacci(n-2);
		}
	}
	
	
}
// 0 1 2 3 4 5 6  7  8
// 1 1 2 3 5 8 13 21 34 