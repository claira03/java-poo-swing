
package gui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class FlowLayoutTest extends JFrame {

	private JButton btn1;
	private JButton btn2;

	public FlowLayoutTest() {

		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(300, 300);

	}

	public static void main(String[] args) {

		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				FlowLayoutTest win = new FlowLayoutTest();
				win.setVisible(true);

			}
		});

	}
}
