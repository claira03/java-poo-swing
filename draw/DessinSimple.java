package draw;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class DessinSimple extends JPanel {

	public DessinSimple() {
		JFrame frame = new JFrame(); // JFrame est la fenêtre principale
		this.setPreferredSize(new Dimension(300, 300));// ajustement de la taille du JPanel w * h
		frame.add(this);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // lors du clique sur le X
		frame.pack();
		frame.setVisible(true);

	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(Color.CYAN);
		g.fillRect(0, 0, 300, 255);
		g.setColor(Color.GREEN);
		g.fillRect(0, 200, 300, 55);
		g.setColor(Color.BLACK);
		// toit
		g.setColor(Color.ORANGE);

	}

	public static void main(String[] args) {
		DessinSimple win = new DessinSimple();
		DessinSimple win2 = new DessinSimple();
	}
}
