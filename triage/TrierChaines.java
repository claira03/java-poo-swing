package triage;

import java.util.Arrays;

public class TrierChaines {
	public static void main(String[] args) {

		String[] noms = { "Bob", "Fred", "Ralph", "Wanda", "Joanna", "billy Joe", "jennifer", "John" };
		// Arrays.sort(noms);
		// Arrays.sort(noms, new ComparerLongueur());
		Arrays.sort(noms, new Alphabetiq());

		for (String nom : noms) {
			System.out.println(nom);
		}
		;
	}

}
