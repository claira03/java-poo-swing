package gui;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class MyFirstWindow extends JFrame implements ActionListener {

	private JButton bouton1;
	private JButton bouton2;

	public MyFirstWindow() {
		this.setTitle("My First Window");
		this.setSize(400, 400);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setVisible(true);

		bouton1 = new JButton("bouton 1");
		bouton2 = new JButton("bouton 2");

		this.setLayout(new FlowLayout());

		this.add(bouton1);
		this.add(bouton2);

		//bouton1.addActionListener(this);
		//bouton2.addActionListener(this);
		
		bouton1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("Clique bouton 1");
				
			}
		});
		
		bouton2.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("Clique bouton 2");
				
			}
		});

	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				MyFirstWindow win = new MyFirstWindow();
			}
		});

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == bouton1)
			System.out.println("Clique bouton 1");
		else
			System.out.println("Clique bouton 2");

	}

}
