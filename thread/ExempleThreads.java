package thread;

public class ExempleThreads {

	public static void main(String[] args) {
		PremierThread fichier1 = new PremierThread("Joel.pdf", 200);
		PremierThread fichier2 = new PremierThread("Devoir1.docx", 400);
		PremierThread fichier3 = new PremierThread("CV.md", 600);

		System.out.println("[main] Lancement des trois téléchargements simulés.");
		fichier1.start();
		System.out.println("[main] Le programme principal peut continuer.");
	}
}
