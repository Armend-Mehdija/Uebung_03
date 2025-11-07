package p3;

public class P3_main {
	public static void main (String[] args) {
		int zahl = 3;
		System.out.println("Die Zahl lautet: " + zahl);
		System.out.println("Das Quadrat der Zahl lautet: " + zahl * zahl);
		if(zahl % 2 == 0) {
			System.out.println("Es handelt sich um eine gerade Zahl.");
		} else {
			System.out.println("Es handelt sich nicht um eine gerade Zahl.");
		}
	}
}
