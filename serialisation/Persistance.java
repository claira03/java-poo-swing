package serialisation;

import java.io.Serializable;
import java.util.Date;

import fraction.Fraction;

public class Persistance implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Date time;

	private int compteur;

	private transient Fraction fraction;

	public Persistance() {
		super();
		time = new Date();
		compteur = 20;

		fraction = new Fraction(1, 2);
	}

	public Date getTime() {
		return time;
	}

	public void setTime(Date time) {
		this.time = time;
	}

	public int getCompteur() {
		return compteur;
	}

	public void setCompteur(int compteur) {
		this.compteur = compteur;
	}

	@Override
	public String toString() {
		return "Persistance [time=" + time + ", compteur=" + compteur + ", fraction=" + fraction + "]";
	}

}
