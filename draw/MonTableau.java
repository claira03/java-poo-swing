package draw;



import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class MonTableau extends JPanel {
	
	
	public MonTableau() {
		JFrame frame = new JFrame(); //JFrame est la fenêtre principale
		this.setPreferredSize(new Dimension(300, 300));//ajustement de la taille du JPanel w * h
		frame.add(this);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //lors du clique sur le X
		frame.pack();
		frame.setVisible(true); 

	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		
		
	}

	public static void main(String[] args) {
		MonTableau win = new MonTableau();
	}
}

