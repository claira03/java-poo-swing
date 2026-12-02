package rectangle;

public class testRectange {

	public static void main(String[] args) {
		Rectangle rectangle1 = new Rectangle();
		Rectangle rectangle2 = new Rectangle(5, 10);
		Rectangle rectangle3 = new Rectangle(7, 7);
		System.out.println(rectangle1);
		System.out.println(rectangle2);
		System.out.println(rectangle3);
		System.out.println("Rectangle 2 est un carré : " + rectangle2.estCarre());
		System.out.println("Rectangle 3 est un carré : " + rectangle3.estCarre());
	}

}
