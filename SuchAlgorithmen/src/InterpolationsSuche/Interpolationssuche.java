package InterpolationsSuche;

import java.util.Random;

public class Interpolationssuche {

	public static long[] getSortedList(int laenge){
		Random rand = new Random(111111);
		long[] zahlenliste = new long[laenge];
		long naechsteZahl = 0;
		
		for(int i = 0; i < laenge; i++){
			naechsteZahl += rand.nextInt(3)+1;
			zahlenliste[i] = naechsteZahl;
		}
		
		return zahlenliste;
	}
	
	
	public static int suche (int listenGroesse, long gesuchteZahl, long[] liste) {
		int von = 0;
		int bis = listenGroesse-1;
		int x = 0;
		long y = gesuchteZahl;
		long[] a = liste;
		int zähler=0;
		while(true) {
			zähler++;
			if(a[von]<a[bis]) {
				x = (int) (von+((bis-von)*((y-a[von])/(a[bis]-a[von]))));
				if(y == a[x]) {
					System.out.println("Anzahl durchläufe: " + zähler);
					return x;
				}
				else if(y<a[x]) {
					von = x-1;
				}
				else {
					bis = x+1;
				}
			}
			else if(y==a[von]) {
				System.out.println("Anzahl durchläufe: " + zähler);
				return von;
			}
			
		}
	}
	
	
	
	
	public static void main(String[] args){
		final int ANZAHL = 20000000; //20.000.000
		
		long[] a = getSortedList(ANZAHL);
		long gesuchteZahl = a[(int) (ANZAHL-ANZAHL*Math.random())];
		
		long time = System.currentTimeMillis();
		
		//Interpolationssuche
		int x = suche(ANZAHL, gesuchteZahl, a);

		
		
		System.out.println(System.currentTimeMillis() - time + "ms");
		System.out.println("Zahl: " + gesuchteZahl);
		System.out.println("Position in der liste: " + x);
		//for(long x: a)
		//	System.out.println(x);		
		
	}
}