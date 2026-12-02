package utils;

import java.util.Scanner;

public class EmailValidator {

	public static void main(String[] args) {
		String email;
		Scanner scanner = new Scanner(System.in);

		System.out.print("Entrez votre adresse courriel : ");
		email = scanner.nextLine();

		// Nettoyage du courriel et convertir en minuscule
		email.trim().toLowerCase();
		System.out.println("\nCourriel nettoye : " + email);

		// Verification du courriel
		int posArobas = email.indexOf('@');
		int posPoint = email.indexOf('.');

		if (posArobas != -1) {
			posPoint = email.indexOf('.', posArobas);
			if (posPoint != -1) {
				System.out.println("Le courriel est valide ! \n");
			}
		} else
			System.out.println("Le courriel est invalide !\n");

		// 6. extraire le nom d'utilisateur
		String username = email.substring(0, posArobas);
		System.out.println("Le nom d'utilisateur est : " + username);

		// 7. extraire le nom de domaine
		String domaine = email.substring(posArobas + 1);
		System.out.println("Le nom de domaine est : " + domaine);

		// 8. Extraire le nom de domaine seulemment
		String justDomaine = email.substring(posArobas + 1, posPoint);
		System.out.println("Le nom de domaine seulement est : " + justDomaine);

		// 9. Extraire l'extension seulement
		String extension = email.substring(posPoint + 1);
		System.out.println("L'extension seulement est : " + extension);

		// 10. Generer une nouvelle adresse
		String newEmail = username + "@college-dev.com";
		System.out.println("\nLa nouvelle adresse est : " + newEmail);

		// 11. Afficher les information

		System.out.println("\n==== AFFICHAGE DES INFORMATIONS ====\n");
		int lastPoint = email.lastIndexOf('.');

		System.out.println("Le nombre total de caractères dans le courriel : " + email.length());
		System.out.println("La position du caractère @ : " + posArobas);
		System.out.println("La position du dernier point: " + lastPoint);
		System.out.println("La première lettre du nom d'utilisateur : " + username.charAt(0));
		System.out.println("La dernière lettre du nom d'utilisateur : " + email.charAt(posArobas - 1));

		// 12. Generer un nombre aleatoire
		int code = (int) (Math.random() * 9000) + 1000;
		System.out.println("\nCode temporaire : " + code);

	}

}
