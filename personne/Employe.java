package personne;

import java.io.Serializable;

public class Employe extends Personne implements Serializable {

	private static final long serialVersionUID = 1L;

	private String employeur;
	private String matricule;

	public Employe(String nom, String prenom, String sexe, int age, String employeur, String matricule) {

		super(nom, prenom, sexe, age);

		this.employeur = employeur;
		this.matricule = matricule;
	}

	public String getEmployeur() {
		return employeur;
	}

	public void setEmployeur(String employeur) {
		this.employeur = employeur;
	}

	public String getMatricule() {
		return matricule;
	}

	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}

	@Override
	public String toString() {
		return super.toString() + ", employeur=" + employeur + ", matricule=" + matricule;
	}
}