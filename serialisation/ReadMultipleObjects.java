package serialisation;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class ReadMultipleObjects {

	public static void main(String[] args) throws Exception {
		FileInputStream fis = new FileInputStream("Objets.ser");
		ObjectInputStream ois = new ObjectInputStream(fis);

		while (fis.available() > 0) {

			Object obj = ois.readObject();

			System.out.println(obj);

			System.out.println("**************");

		}

		ois.close();
		fis.close();

	}

}
