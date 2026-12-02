package fraction;

import java.io.Serializable;
import java.util.Objects;

public class Fraction implements Serializable {

	private static final long serialVersionUID = 1L;

	private int numerateur;
	private int denominateur;

	// Const par defaut
	public Fraction() {
		super();
		this.numerateur = 1;
		this.denominateur = 1;
	}

	// Const parametre
	public Fraction(int numerateur) {
		super();
		this.numerateur = numerateur;
		this.denominateur = 1;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(denominateur), Integer.valueOf(numerateur));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Fraction other = (Fraction) obj;
		return denominateur == other.denominateur && numerateur == other.numerateur;
	}

	// Const parametre
	public Fraction(int numerateur, int denominateur) {
		super();
		this.numerateur = numerateur;
		this.denominateur = 1;
		setDenominateur(denominateur);
	}

	// getters et setters
	public int getNumerateur() {
		return numerateur;
	}

	public void setNumerateur(int numerateur) {
		this.numerateur = numerateur;
	}

	public int getDenominateur() {
		return denominateur;
	}

	public void setDenominateur(int deno) {
		if (deno != 0)
			denominateur = deno;
	}

	public Fraction afficher() {
		return this;
	}

	@Override
	public String toString() {
		return numerateur + "/" + denominateur;
	}

	public double retournerDecimale() {
		return (double) numerateur / denominateur;
	}

	public Fraction inverser() {
		int echange;
		if (numerateur != 0) {
			echange = numerateur;
			numerateur = denominateur;
			denominateur = echange;
		}
		return this;
	}

	public Fraction ajouter(Fraction f2) {
		this.numerateur = this.numerateur * f2.denominateur + this.denominateur * f2.numerateur;
		this.denominateur = this.denominateur * f2.denominateur;
		return this;
	}

	public Fraction additionner(Fraction f2) {
		Fraction resultat = new Fraction(this.numerateur, this.denominateur);
		resultat.ajouter(f2);

		return resultat;
	}

	public Fraction soustraire(Fraction f2) {
		Fraction resultat = new Fraction();

		resultat.setNumerateur(
				f2.getDenominateur() * this.getNumerateur() - this.getDenominateur() * f2.getNumerateur());

		resultat.setDenominateur(this.getDenominateur() * f2.getDenominateur());

		return resultat;
	}

	public Fraction diviser(Fraction f2) {
		Fraction resultat = new Fraction(f2.numerateur, f2.denominateur);
		resultat.inverser();
		return this.multiplier(resultat);
	}

	public Fraction multiplier(Fraction f2) {
		return new Fraction(this.numerateur * f2.numerateur, this.denominateur * f2.denominateur);
	}
}
