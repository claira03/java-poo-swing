package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.SwingConstants;

public class CouleurWindow extends JFrame {

	private JPanel pCouleur;

	private JLabel lblRouge;
	private JLabel lblVert;
	private JLabel lblBleu;

	private JScrollBar jsbRouge;
	private JScrollBar jsbVert;
	private JScrollBar jsbBleu;

	public CouleurWindow() {
		// Configuration de la fenetre
		this.setTitle("Couleur Window");
		this.setSize(400, 300);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		setVisible(true);
		this.setResizable(false);

		// Creation des JScrollBar
		jsbRouge = new JScrollBar(JScrollBar.HORIZONTAL, 56, 1, 0, 256);
		jsbVert = new JScrollBar(JScrollBar.HORIZONTAL, 20, 1, 0, 256);
		jsbBleu = new JScrollBar(JScrollBar.HORIZONTAL, 220, 1, 0, 256);
		jsbRouge = new JScrollBar(JScrollBar.HORIZONTAL, 56, 1, 0, 256);
		jsbVert = new JScrollBar(JScrollBar.HORIZONTAL, 20, 1, 0, 256);
		jsbBleu = new JScrollBar(JScrollBar.HORIZONTAL, 220, 1, 0, 256);

		// Creation des Label JScrollBar
		lblRouge = new JLabel("Rouge : 0");
		lblVert = new JLabel("Vert : 0");
		lblBleu = new JLabel("Bleu : 0");

		// Espace couleur
		pCouleur = new JPanel(new BorderLayout());

		JLabel lblTexte = new JLabel("Espace couleur");
		pCouleur.add(lblTexte);
		this.add(pCouleur, BorderLayout.CENTER);
		lblTexte.setHorizontalAlignment(SwingConstants.CENTER);
		pCouleur.setBackground(Color.lightGray);

		// Espace Control
		JPanel pControl = new JPanel(new GridLayout(3, 2));
		this.add(pControl, BorderLayout.SOUTH);
		pControl.add(lblRouge);
		pControl.add(jsbRouge);
		pControl.add(lblVert);
		pControl.add(jsbVert);
		pControl.add(lblBleu);
		pControl.add(jsbBleu);

		jsbRouge.addAdjustmentListener(e -> mettreAJourInterface());
		jsbVert.addAdjustmentListener(e -> mettreAJourInterface());
		jsbBleu.addAdjustmentListener(e -> mettreAJourInterface());

		mettreAJourInterface();
		setVisible(true);
	}

	private void mettreAJourInterface() {

		int rouge = jsbRouge.getValue();
		int vert = jsbVert.getValue();
		int bleu = jsbBleu.getValue();

		lblRouge.setText("Rouge : " + rouge);
		lblVert.setText("Vert : " + vert);
		lblBleu.setText("Bleu : " + bleu);

		pCouleur.setBackground(new Color(rouge, vert, bleu));
		// Changer le titre en hexa
		String hex = String.format("#%02X%02X%02X", rouge, vert, bleu);

		this.setTitle("RGB (" + rouge + ", " + vert + ", " + bleu + ") " + hex);
	}

	public static void main(String[] args) {
		new CouleurWindow();

	}
}
