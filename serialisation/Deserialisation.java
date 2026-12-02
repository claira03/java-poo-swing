package serialisation;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Deserialisation {

	public static void main(String[] args) throws Exception {
		FileInputStream fis = new FileInputStream("persistance.ser");
		ObjectInputStream in = new ObjectInputStream(fis);

		Persistance persistance;

		persistance = (Persistance) in.readObject();

		System.out.println(persistance);

		in.close();
		fis.close();
	}

}
