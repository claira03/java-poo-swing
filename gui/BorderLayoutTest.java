
package gui;


import javax.swing.*;



public class BorderLayoutTest extends JFrame{
    private JButton btn1;
    private JButton btn2;
    private JButton btn3;
    private JButton btn4;
    private JButton btn5;
    
    
    public BorderLayoutTest(){
      
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 400);
        
        
    }
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				 BorderLayoutTest win = new BorderLayoutTest();
                  win.setVisible(true);
			}
		});

       
       
    }
}
