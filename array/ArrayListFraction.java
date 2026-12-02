package fraction;

import java.util.ArrayList;
import java.util.Random;

public class ArrayListFraction {

	public static void main(String[] args) {
		ArrayList<Fraction> aFractions = new ArrayList<Fraction>();
		Random rand = new Random();

		// Remplir ArrayList avec 10 Fractions
		for (int i = 0; i < 10; i++) {
			aFractions.add(new Fraction(rand.nextInt(1, 21), rand.nextInt(1, 21)));
		}

		// Affichage
		for (Fraction f : aFractions) {
			System.out.println(f + " (" + f.retournerDecimale() + ")");
		}

		// Trier
		// Collections.sort(aFraction);
		// reafficher
		System.out.println("*****************************");
		System.out.println("****Affichage trie***********");
		// Affichage
		for (Fraction f : aFractions) {
			System.out.println(f + " (" + f.retournerDecimale() + ")");
		}
	}

}
