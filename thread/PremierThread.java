package thread;

public class PremierThread extends Thread {

	private String nomFichier;
	private int delaiParEtape;

	public PremierThread(String nomFichier, int delaiParEtape) {
		super("Téléchargement de " + nomFichier);
		this.nomFichier = nomFichier;
		this.delaiParEtape = delaiParEtape;
	}

	@Override
	public void run() {
		System.out.println(nomFichier + " démarre sur le Thread  " + Thread.currentThread().getName() + " ».");

		for (int etape = 1; etape <= 10; etape++) {
			try {
				// Simule le temps nécessaire pour télécharger 10 % du fichier.
				Thread.sleep(delaiParEtape);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			String barre = "#".repeat(etape) + ".".repeat(10 - etape);
			int pourcentage = etape * 10;
			System.out.println(nomFichier + " [" + barre + "] " + pourcentage + " %");
		}

		System.out.println(nomFichier + " — Téléchargement terminé !");
	}
}
