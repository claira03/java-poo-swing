package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.SwingConstants;

public class CouleurWindowV2 extends JFrame {

	private JPanel pCouleur;

	private JLabel lblRouge;
	private JLabel lblVert;
	private JLabel lblBleu;

	private JScrollBar jsbRouge;
	private JScrollBar jsbVert;
	private JScrollBar jsbBleu;
	private JButton btnCopier;
	private JButton btnCouleur;

	public CouleurWindowV2() {
		// Configuration de la fenetre
		this.setTitle("Couleur Window");
		this.setSize(300, 300);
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

		// Creation des boutons
		btnCopier = new JButton("Copier dans le presse papier");
		btnCouleur = new JButton("Changer la couleur");

		// Espace couleur
		pCouleur = new JPanel(new BorderLayout());

		JLabel lblTexte = new JLabel("Espace couleur");
		pCouleur.add(lblTexte);
		this.add(pCouleur, BorderLayout.CENTER);
		lblTexte.setHorizontalAlignment(SwingConstants.CENTER);
		pCouleur.setBackground(Color.lightGray);

		// Espace bouton
		JPanel pBoutons = new JPanel(new GridLayout(2, 1, 0, 10));

		pBoutons.add(btnCopier);
		pBoutons.add(btnCouleur);

		// Espace Control
		JPanel pControl = new JPanel(new GridLayout(3, 2));
		JPanel pSouth = new JPanel(new BorderLayout());

		pSouth.add(pControl, BorderLayout.CENTER);
		pSouth.add(pBoutons, BorderLayout.SOUTH);

		this.add(pSouth, BorderLayout.SOUTH);
		pControl.add(lblRouge);
		pControl.add(jsbRouge);
		pControl.add(lblVert);
		pControl.add(jsbVert);
		pControl.add(lblBleu);
		pControl.add(jsbBleu);
		pControl.add(jsbBleu);

		jsbRouge.addAdjustmentListener(e -> mettreAJourInterface());
		jsbVert.addAdjustmentListener(e -> mettreAJourInterface());
		jsbBleu.addAdjustmentListener(e -> mettreAJourInterface());

		btnCopier.addActionListener(e -> {

			int rouge = jsbRouge.getValue();
			int vert = jsbVert.getValue();
			int bleu = jsbBleu.getValue();

			String rgb = "rgb(" + rouge + ", " + vert + ", " + bleu + ")";

			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(rgb), null);
			btnCopier.setText("Copié !");
		});

		mettreAJourInterface();

		btnCouleur.addActionListener(e -> {

			// 1. Récupérer la couleur actuelle
			Color couleurActuelle = new Color(jsbRouge.getValue(), jsbVert.getValue(), jsbBleu.getValue());

			// 2. Afficher le sélecteur
			Color nouvelleCouleur = JColorChooser.showDialog(this, "Choisir une couleur", couleurActuelle);

			// 3. Vérifier que l'utilisateur a cliqué sur OK
			if (nouvelleCouleur != null) {

				// 4-5-6 : tout passe par la même méthode
				appliquerCouleur(nouvelleCouleur);
			}
		});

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

	private void appliquerCouleur(Color couleur) {

		jsbRouge.setValue(couleur.getRed());
		jsbVert.setValue(couleur.getGreen());
		jsbBleu.setValue(couleur.getBlue());

		mettreAJourInterface();
	}

	public static void main(String[] args) {
		new CouleurWindowV2();

	}
}
