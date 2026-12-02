package rectangle;

import java.awt.Color;
import java.awt.Rectangle;

public class RectangleCouleur extends Rectangle {

	private Color couleur;

	public RectangleCouleur() {
		super();
		couleur = new Color(0, 0, 0);
	}

	public RectangleCouleur(int x, int y, int width, int height, Color couleur) {
		super(x, y, width, height);
		this.couleur = couleur;
	}

	public Color getCouleur() {
		return couleur;
	}

	public void setCouleur(Color couleur) {
		this.couleur = couleur;
	}

	public void setCouleur(int r, int g, int b) {
		this.couleur = new Color(r, g, b);
	}

	@Override
	public String toString() {
		return "RectangleCouleur [couleur=" + couleur + ", x=" + x + ", y=" + y + ", width=" + width + ", height="
				+ height + "]";
	}

	public boolean memeCouleur(RectangleCouleur autreRect) {
		return this.couleur.equals(autreRect.couleur);
	}
}
