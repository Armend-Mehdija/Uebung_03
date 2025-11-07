package p1;

public class P1_main {
	public static void main(String [] args) {
		int wuerfel = (int) (Math.random() * 6) + 1;
		System.out.println(wuerfel);
		if (wuerfel == 1 || wuerfel == 4) {
			System.out.println("Sie haben gewonnen");
		}
		if (wuerfel == 2) {
			System.out.println("Sie haben verloren");
		}
		if (wuerfel == 5) {
			System.out.println("Es ist Unentschieden");
		}
	}
}
