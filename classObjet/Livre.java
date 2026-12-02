package classObjet;

import java.util.Objects;

public class Livre {

	private String isbn;
	private String titre;
	private String auteur;
	private double prix;

	public Livre(String isbn, String titre, String auteur, double prix) {
		super();
		this.isbn = isbn;
		this.titre = titre;
		this.auteur = auteur;
		this.prix = prix;
	}

	public Livre() {
		// TODO Auto-generated constructor stub
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public String getAuteur() {
		return auteur;
	}

	public void setAuteur(String auteur) {
		this.auteur = auteur;
	}

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	@Override
	public String toString() {
		return "ISBN : " + isbn + "\nTitre : " + titre + "\nAuteur : " + auteur + "\nPrix : " + prix;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Livre other = (Livre) obj;
		return Objects.equals(isbn, other.isbn);
	}

	public static void main(String[] args) {

		Livre livre1 = new Livre("978-123456", "Introduction à Java", "Jean Tremblay", 49.95);

		System.out.println(livre1);

		Livre livre2 = new Livre("978-123456", "Introduction à Java", "Jean Tremblay", 49.95);
		Livre livre3 = new Livre("978-987654", "Programmation Java", "Marie Leblanc", 39.95);

		System.out.println(livre1.equals(livre2));
		System.out.println(livre1.equals(livre3));
		System.out.println(livre1.equals(livre1));
		System.out.println(livre1.equals(null));

	}

}
