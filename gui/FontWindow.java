// Nom : Claira Cyntiche 

package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Hashtable;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class FontWindow extends JFrame implements ActionListener {
	private JButton btnTab[];

	public FontWindow() {

		// Configuration de la fenetre
		this.setTitle("Font Window");
		this.setSize(400, 500);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);

		JLabel lblTexte = new JLabel("Claira");
		lblTexte.setFont(new Font("SansSerif", Font.PLAIN, 72));

		// BorderLayout : le label occupe toute la largeur
		JPanel pTexte = new JPanel(new BorderLayout());
		pTexte.add(lblTexte, BorderLayout.CENTER);
		this.add(pTexte, BorderLayout.CENTER);
		lblTexte.setHorizontalAlignment(SwingConstants.CENTER);
		// lblTexte.setBorder(BorderFactory.createLineBorder(Color.RED));

		// SUD : pControls qui contient les 4 autres panneaux
		// Version 3 : Les 5panneaux de controls
		JPanel pControls = new JPanel(new GridLayout(5, 1));

		// pFont : la liste déroulante
		// String[] polices = { "Arial", "Serif", "SansSerif", "Monospaced" };
		GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
		String[] polices = ge.getAvailableFontFamilyNames();
		JComboBox<String> cmbPolice = new JComboBox<String>(polices);

		JPanel pFont = new JPanel();
		pFont.add(cmbPolice);

		// pStyle : les deux cases à cocher
		JCheckBox chkItalic = new JCheckBox("Italic");
		JCheckBox chkBold = new JCheckBox("Bold");

		JPanel pStyle = new JPanel();
		pStyle.add(chkItalic);
		pStyle.add(chkBold);

		// pSize : les trois boutons radio
		JRadioButton rbSmall = new JRadioButton("Small");
		rbSmall.setToolTipText("24 points");
		JRadioButton rbMedium = new JRadioButton("Medium");
		rbSmall.setToolTipText("44 points");
		JRadioButton rbLarge = new JRadioButton("Large");
		rbSmall.setToolTipText("90 points");

		// Le ButtonGroup fait qu'un seul bouton peut être sélectionné à la fois
		ButtonGroup groupe = new ButtonGroup();
		groupe.add(rbSmall);
		groupe.add(rbMedium);
		groupe.add(rbLarge);
		rbLarge.setSelected(true);

		ActionListener updateFont = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				// Police
				String nomPolice = (String) cmbPolice.getSelectedItem();

				// Style
				int style = Font.PLAIN;

				if (chkBold.isSelected())
					style += Font.BOLD;

				if (chkItalic.isSelected())
					style += Font.ITALIC;

				// Taille
				int taille;

				if (rbSmall.isSelected())
					taille = 24;
				else if (rbMedium.isSelected())
					taille = 44;
				else
					taille = 72;

				// Mise à jour du JLabel
				lblTexte.setFont(new Font(nomPolice, style, taille));

			}
		};
		rbSmall.addActionListener(updateFont);
		rbMedium.addActionListener(updateFont);
		rbLarge.addActionListener(updateFont);

		cmbPolice.addActionListener(updateFont);

		chkItalic.addActionListener(updateFont);
		chkBold.addActionListener(updateFont);

		JPanel pSize = new JPanel();
		// on ajoute aussi les boutons au panneau
		pSize.add(rbSmall);
		pSize.add(rbMedium);
		pSize.add(rbLarge);

		JSlider slider = new JSlider(1, 3, 2);
		slider.setMajorTickSpacing(1);
		// slider.setMinorTickSpacing(1);
		slider.setPaintTicks(true);
		slider.setSnapToTicks(true);

		Hashtable<Integer, JLabel> textes = new Hashtable<Integer, JLabel>();
		textes.put(1, new JLabel("Gauche"));
		textes.put(2, new JLabel("Centrer"));
		textes.put(3, new JLabel("Droite"));
		slider.setLabelTable(textes);
		slider.setPaintLabels(true);

		JPanel pSlider = new JPanel();
		pSlider.add(slider);

		JTextField txtTexte = new JTextField("Claira", 15);
		JPanel pTextField = new JPanel();
		pTextField.add(txtTexte);

		// On ajoute les 4 panneaux dans pControls, puis pControls en bas
		pControls.add(pFont);
		pFont.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		pControls.add(pStyle);
		pStyle.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		pControls.add(pSize);
		pSize.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		pControls.add(pSlider);
		pSlider.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		pControls.add(pTextField);
		this.add(pControls, BorderLayout.SOUTH);

		slider.addChangeListener(new ChangeListener() {
			@Override
			public void stateChanged(ChangeEvent e) {
				int position = slider.getValue();
				if (position == 1)
					lblTexte.setHorizontalAlignment(SwingConstants.LEFT);
				else if (position == 2)
					lblTexte.setHorizontalAlignment(SwingConstants.CENTER);
				else
					lblTexte.setHorizontalAlignment(SwingConstants.RIGHT);
			}
		});

		DocumentListener ecouteurDocument = new DocumentListener() {

			@Override
			public void insertUpdate(DocumentEvent e) {
				lblTexte.setText(txtTexte.getText());
			}

			@Override
			public void removeUpdate(DocumentEvent e) {
				lblTexte.setText(txtTexte.getText());
			}

			@Override
			public void changedUpdate(DocumentEvent e) {
				lblTexte.setText(txtTexte.getText());
			}
		};
		txtTexte.getDocument().addDocumentListener(ecouteurDocument);

		this.setVisible(true);

		// cmbPolice.setSelectedIndex(0);
		rbLarge.doClick();
	}

	public static void main(String[] args) {
		new FontWindow();

	}

	public void actionPerformed(ActionEvent e) {
		System.out.println("Done");
	}

}
