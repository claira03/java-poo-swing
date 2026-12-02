package fraction;

public class TestFraction {

	public static void main(String[] args) {
		Fraction f1 = new Fraction(1,2);
		Fraction f2 = new Fraction(1,4);
		Fraction f3 = new Fraction(3,8);
		Fraction f4 = new Fraction(5);
		Fraction f5 = new Fraction();
		
		System.out.println("f1 = " + f1);
		System.out.println("f2 = " + f2);
		System.out.println("f3 = " + f3);
		System.out.println("f4 = " + f4);
		System.out.println("f5 = " + f5);
		
		System.out.println("********* Valeur décimale ************");
		System.out.println("f1 = " + f1.retournerDecimale());
		System.out.println("f2 = " + f2.retournerDecimale());
		System.out.println("f3 = " + f3.retournerDecimale());
		System.out.println("f4 = " + f4.retournerDecimale());
		System.out.println("f5 = " + f5.retournerDecimale());
		
		System.out.println("********************************");
		
		System.out.println("****Méthode afficher() de f1****");
		f1.afficher();
		System.out.println("\n*********************************");
		
		System.out.println("****Méthode ajouter****");
		System.out.println("f1.ajouter(f2);");
		f1.ajouter(f2);
		System.out.println("Après la méthode");
		System.out.println("f1 = " + f1);
		System.out.println("f2 = " + f2);
		System.out.println("**************************");
		
		System.out.println("****Méthode additionner****");
		System.out.println("f3= f1.additionner(f2);");
		f3 = f1.additionner(f2);
		System.out.println("Après la méthode");
		System.out.println("f1 = " + f1);
		System.out.println("f2 = " + f2);
		System.out.println("f3 = " + f3);
		System.out.println("**************************");
		
		
		System.out.println("****Méthode soustraire****");
		System.out.println("f3= f1.soustraire(f2);");
		f3 = f1.soustraire(f2);
		System.out.println("Après la méthode");
		System.out.println("f1 = " + f1);
		System.out.println("f2 = " + f2);
		System.out.println("f3 = " + f3);
		System.out.println("**************************");

		System.out.println("****Méthode multiplier****");
		System.out.println("f3= f1.multiplier(f2);");
		f3 = f1.multiplier(f2);
		System.out.println("Après la méthode");
		System.out.println("f1 = " + f1);
		System.out.println("f2 = " + f2);
		System.out.println("f3 = " + f3);
		System.out.println("**************************");
		
		System.out.println("****Méthode diviser****");
		System.out.println("f3= f1.diviser(f2);");
		f3 = f1.diviser(f2);
		System.out.println("Après la méthode");
		System.out.println("f1 = " + f1);
		System.out.println("f2 = " + f2);
		System.out.println("f3 = " + f3);
		System.out.println("**************************");
		
	}

}
