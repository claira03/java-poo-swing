package draw;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MyTableau extends JPanel {

	public MyTableau() {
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
		g.fillRect(20, 40, 30, 40);

	}

	public static void main(String[] args) {
		MyTableau win = new MyTableau();
	}
}
