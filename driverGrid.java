package gui;

import javax.swing.SwingUtilities;

public class driverGrid {

	public static void main(String[] args) {
		
		
		SwingUtilities.invokeLater(new Runnable() {
			
			@Override
			public void run() {
				gridGUI projectGUI = new gridGUI();
				
			}
			
		});
		
		
		
	}

}
