package array;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class ArraysManipulation {

	public static void main(String[] args) {
		Random rand = new Random();
		Scanner scan = new Scanner(System.in);
		int[] nombres = new int[10];

		for (int i = 0; i < nombres.length; i++) {
			nombres[i] = rand.nextInt(1, 101);
			System.out.println(nombres[i]);
		}

		// truer et reafficcher
		System.out.println("Tableau trie");
		Arrays.sort(nombres);
		for (int i : nombres) {
			System.out.println(i);
		}

		// Rechercher un nombre
		int nbre;
		int index;
		System.out.println("Quel nombre voulez-vous rechercher?");
		nbre = scan.nextInt();
		System.out.println("Le nombre que vous voulez est " + nbre);

		//
		index = Arrays.binarySearch(nombres, nbre);

		if (nbre >= 0) {
			System.out.println(nbre + "est a l'index " + index);
		} else {
			System.out.println(nbre + "n'est pas dans le tableau");
		}

		// Affichage du tableau
		System.out.println(Arrays.toString(nombres));
	}

}
