package serialisation;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Serialisation {

	public static void main(String[] args) throws Exception {

		FileOutputStream fos = new FileOutputStream("persistance.ser");
		ObjectOutputStream out = new ObjectOutputStream(fos);

		Persistance persistance = new Persistance();

		// System.out.println(persistance);

		out.writeObject(persistance);

		out.close();
		fos.close();

	}

}
