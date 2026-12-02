//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.*;
//public class Panneau extends JPanel

package draw;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
//import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class AfficherPoints extends JPanel {

	public static final int LARGEUR = 500;
	public static final int HAUTEUR = 500;
	public static final int NB_POINT = 100;
	public static final Point POINT_CENTRAL = new Point(250, 250);

	// Version 1 : ArrayList
	// private ArrayList<Point> aPoints;

	// Version 2 : LinkedList
	private LinkedList<Point> aPoints;

	public AfficherPoints() {

		aPoints = new LinkedList<Point>();

		Random rand = new Random();
		for (int i = 0; i < NB_POINT; i++) {
			int x = rand.nextInt(LARGEUR);
			int y = rand.nextInt(HAUTEUR);
			aPoints.add(new Point(x, y));
		}

		JFrame frame = new JFrame("Afficher Points");
		this.setPreferredSize(new Dimension(LARGEUR, HAUTEUR));
		frame.add(this);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		// 1. Dessiner les points (noir, 1 x 1)
		g.setColor(Color.BLACK);
		for (Point point : aPoints) {
			g.drawRect(point.x, point.y, 1, 1);
		}

		// 2. Dessiner le point central (rouge, plus gros)
		g.setColor(Color.RED);
		g.fillRect(POINT_CENTRAL.x - 3, POINT_CENTRAL.y - 3, 6, 6);

		// 3. Trouver le plus près et le plus loin
		double distance;
		double distanceLoin = aPoints.get(0).distance(POINT_CENTRAL);
		double distancePres = distanceLoin;
		int indexLoin = 0;
		int indexPres = 0;

		for (int i = 1; i < aPoints.size(); i++) {
			distance = aPoints.get(i).distance(POINT_CENTRAL);

			if (distance > distanceLoin) {
				distanceLoin = distance;
				indexLoin = i;
			}
			if (distance < distancePres) {
				distancePres = distance;
				indexPres = i;
			}
		}

		Point pointPres = aPoints.get(indexPres);
		Point pointLoin = aPoints.get(indexLoin);

		// 4. Tracer les lignes vertes (épaisseur 2 : défi)
		Graphics2D g2d = (Graphics2D) g;
		g2d.setStroke(new BasicStroke(2));
		g2d.setColor(Color.GREEN);
		g2d.drawLine(POINT_CENTRAL.x, POINT_CENTRAL.y, pointPres.x, pointPres.y);
		g2d.drawLine(POINT_CENTRAL.x, POINT_CENTRAL.y, pointLoin.x, pointLoin.y);
	}

	public static void main(String[] args) {
		new AfficherPoints();
	}
}