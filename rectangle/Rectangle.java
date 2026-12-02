package rectangle;

public class Rectangle {

	private double hauteur;
	private double largeur;

	public Rectangle(double hauteur, double largeur) {
		super();
		this.setHauteur(hauteur);
		this.setLargeur(largeur);
	}

	public Rectangle() {
		super();
		this.hauteur = 0;
		this.largeur = 0;
	}

	public double getHauteur() {
		return hauteur;
	}

	public void setHauteur(double hauteur) {
		this.hauteur = hauteur;
	}

	public double getLargeur() {
		return largeur;
	}

	public void setLargeur(double largeur) {
		this.largeur = largeur;
	}

	public double aire() {
		return largeur * hauteur;
	}

	public boolean estCarre() {
		if (hauteur > 0 || hauteur == largeur)
			return true;
		else
			return false;
	}

	public static void main(String[] args) {

	}

}
