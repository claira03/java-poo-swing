package serialisation;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Date;

import fraction.Fraction;
import personne.Employe;
import personne.Personne;

public class WriteMultipleObjects {

	public static void main(String[] args) throws Exception {
		Personne pers = new Personne("Boudreau", "Joel", "Masculin", 53);
		Employe emp = new Employe("Watcha", "Paul", "Masculin", 28, "CCNB", "E10021");

		Date today = new Date();

		Fraction fraction = new Fraction(1, 2);

		FileOutputStream fos = new FileOutputStream("Objets.ser");
		ObjectOutputStream oos = new ObjectOutputStream(fos);

		oos.writeObject(pers);
		oos.writeObject(emp);
		oos.writeObject(today);
		oos.writeObject(fraction);

		System.out.println("Les objets sont sérialisés");

		oos.close();
		fos.close();

	}

}
