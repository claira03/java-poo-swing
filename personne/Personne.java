package personne;

import java.io.Serializable;

public class Personne implements Serializable {

	private static final long serialVersionUID = 1L;

	public static final int AGE_MIN = 0;
	public static final int AGE_MAX = 120;

	private String nom;
	private String prenom;
	private String sexe;
	private int age;

	public Personne() {
		this.nom = "N/A";
		this.prenom = "N/A";
		this.sexe = "N/A";
		this.age = 0;
	}

	public Personne(String nom, String prenom, String sexe, int age) {
		setNom(nom);
		setPrenom(prenom);
		setSexe(sexe);
		setAge(age);
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getSexe() {
		return sexe;
	}

	public void setSexe(String sexe) {
		this.sexe = sexe;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age >= AGE_MIN && age <= AGE_MAX)
			this.age = age;
		else
			System.out.println(Personne.AGE_MIN);
	}

	@Override
	public String toString() {
		return "Nom : " + nom + "\nPrenom : " + prenom + "\nSexe : " + sexe + "\nAge : " + age;
	}

	public void print() {
		System.out.println(this.toString());
	}

	public static void main(String[] args) {
		Personne personne1 = new Personne("Claira", "Cynt", "F", 125);
		personne1.print();
		// personne2.toString()
	}

}
