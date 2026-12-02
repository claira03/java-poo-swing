package gui;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class CalculWindow extends JFrame implements ActionListener {

	private static final int NB_COLONNES = 10;
	private static final Dimension TAILLE_BOUTON = new Dimension(120, 25);

	private JButton btnAddition;
	private JButton btnSoustraction;

	private JTextField txtNombre1;
	private JTextField txtNombre2;
	private JTextField txtResultat;

	public CalculWindow() {
		this.setTitle("Calcul Window");
		this.setSize(250, 400);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setLayout(new FlowLayout());

		// Création des composants
		txtNombre1 = new JTextField(NB_COLONNES);
		txtNombre2 = new JTextField(NB_COLONNES);
		txtResultat = new JTextField(NB_COLONNES);

		txtNombre1.setHorizontalAlignment(JTextField.RIGHT);
		txtNombre2.setHorizontalAlignment(JTextField.RIGHT);
		txtResultat.setHorizontalAlignment(JTextField.RIGHT);
		txtResultat.setEditable(false);

		btnAddition = new JButton("Addition");
		btnSoustraction = new JButton("Soustraction");
		btnAddition.setPreferredSize(TAILLE_BOUTON);
		btnSoustraction.setPreferredSize(TAILLE_BOUTON);

		// Ajout dans la fenêtre, dans l'ordre d'affichage
		this.add(new JLabel("Nombre 1 :"));
		this.add(txtNombre1);
		this.add(new JLabel("Nombre 2 :"));
		this.add(txtNombre2);
		this.add(btnAddition);
		this.add(btnSoustraction);
		this.add(new JLabel("Résultat :"));
		this.add(txtResultat);

		// Les deux boutons préviennent cette classe (this) quand on clique
		btnAddition.addActionListener(this);
		btnSoustraction.addActionListener(this);

		// En dernier : une fois tout ajouté
		this.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		int nombre1;
		int nombre2;

		// Validation du nombre 1
		try {
			nombre1 = Integer.parseInt(txtNombre1.getText().trim());
		} catch (NumberFormatException nfe) {
			JOptionPane.showMessageDialog(this, "Nombre 1 non valide.");
			txtNombre1.setText("");
			txtNombre1.requestFocus();
			return; // on ne fait pas le calcul
		}

		// Validation du nombre 2
		try {
			nombre2 = Integer.parseInt(txtNombre2.getText().trim());
		} catch (NumberFormatException nfe) {
			JOptionPane.showMessageDialog(this, "Nombre 2 non valide.");
			txtNombre2.setText("");
			txtNombre2.requestFocus();
			return;
		}

		// Quel bouton a été cliqué ?
		int resultat;
		if (e.getSource() == btnAddition) {
			resultat = nombre1 + nombre2;
		} else {
			resultat = nombre1 - nombre2;
		}

		txtResultat.setText(String.valueOf(resultat));
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new CalculWindow();
			}
		});
	}
}