package draw;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import rectangle.RectangleCouleur;

public class RectangleCliqueV3 extends JPanel implements MouseListener {

	private static final int NB_RECTS = 100;
	private static final int SIZE = 600;
	private static final int PANEL_SIZE = 600;
	private static final int NB_RECTANGLES = 100;
	private static final int MIN_RECT_SIZE = 35;

	int nbClics = 0;

	private ArrayList<RectangleCouleur> aRects;

	public RectangleCliqueV3() {
		JFrame frame = new JFrame(); // JFrame est la fenêtre principale
		this.setPreferredSize(new Dimension(SIZE, SIZE));// ajustement de la taille du JPanel w * h
		frame.add(this);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // lors du clique sur le X
		frame.pack();
		frame.setVisible(true);

		aRects = new ArrayList<RectangleCouleur>(NB_RECTS);

		generateRectangles();

		this.addMouseListener(this);

	}

	private void generateRectangles() {

		Random rand = new Random();

		int x;
		int y;
		int width;
		int height;
		int red;
		int green;
		int blue;

		for (int i = 0; i < NB_RECTS; i++) {

			width = rand.nextInt(SIZE - MIN_RECT_SIZE + 1) + MIN_RECT_SIZE;
			// width = rand.nextInt(SIZE + 1);
			height = rand.nextInt(SIZE + 1);

			x = rand.nextInt(SIZE - width + 1);
			y = rand.nextInt(SIZE - height + 1);
			// width = rand.nextInt(0, SIZE);
			// height = rand.nextInt(0, SIZE);

			red = rand.nextInt(0, 256);
			green = rand.nextInt(0, 256);
			blue = rand.nextInt(0, 256);

			aRects.add(new RectangleCouleur(x, y, width, height, new Color(red, green, blue)));

		}

	}

	@Override
	public void mousePressed(MouseEvent e) {
		nbClics++;
	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}

	public void mouseMove(MouseEvent e) {

	}

	@Override
	public void mouseClicked(MouseEvent e) {
		for (int i = aRects.size() - 1; i >= 0; i--) {
			if (aRects.get(i).contains(e.getPoint())) {
				aRects.remove(i);
			}
		}
		repaint();

		if (aRects.isEmpty()) {
			long tempsDebut = 0;
			long tempsMs = System.currentTimeMillis() - tempsDebut;
			long secondes = tempsMs / 1000;

			JOptionPane.showMessageDialog(this, "Vous avez réussi à enlever les " + NB_RECTS + " rectangles en "
					+ nbClics + " clics.\n" + "Votre temps : " + secondes + " secondes.");
		}
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		for (RectangleCouleur rect : aRects) {

			g.setColor(rect.getCouleur());
			g.fillRect(rect.x, rect.y, rect.width, rect.height);
			g.setColor(Color.BLACK);
			g.drawRect(rect.x, rect.y, rect.width, rect.height);

			System.out.println(rect);
		}

		g.drawString("Nombre de clique: " + nbClics + "Rectangle restants : " + aRects.size(), 50, 650);

	}

	public static void main(String[] args) {
		// RectangleCliqueV3 win = new RectangleCliqueV3();
		new RectangleCliqueV3();

	}
}
