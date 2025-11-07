package h3;

public class H3_main {
	public static void main (String[] args) {
		int max = 5; int fix = 2; int wartend = 2;
		boolean istVoll = true;
		if (fix < max && wartend > 0) {
			int freiePlätze = max - fix;
			if (wartend < freiePlätze) {
				freiePlätze = wartend;
			}
			wartend = wartend - freiePlätze;
			fix = fix + freiePlätze;
		}
		if (max == fix) {
			istVoll = true;
		} else {
			istVoll = false;
		}
		System.out.println("maximale Anazhl an Plätzen: " + max);
		System.out.println("Fixe anzahl an Plätzen: " + fix);
		System.out.println("Anzahl an wartenden Personen: " + wartend);
		System.out.println("Ist es bereits voll? " + istVoll);
	}
}
