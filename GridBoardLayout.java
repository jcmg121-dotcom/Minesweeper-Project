package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class GridBoardLayout extends JPanel implements ActionListener {

	private JButton[][] board;
	private final static int NUM_ROWS = 10;
	private final static int NUM_COLS = 10;

	public GridBoardLayout() {
		super();
		setLayout(new GridLayout(NUM_ROWS, NUM_COLS));
		displayBoard();
	}

	private void displayBoard() {
		board = new JButton[NUM_ROWS][NUM_COLS];
		Font bigFont = new Font(Font.SANS_SERIF, Font.BOLD, 40);
		for (int row = 0; row < NUM_ROWS; ++row) {
			for (int col = 0; col < NUM_COLS; ++col) {
				board[row][col] = new JButton();
				board[row][col].setFont(bigFont);
				board[row][col].setForeground(Color.BLUE);
				board[row][col].addActionListener(this); // Button will be able to listen
				board[row][col].setEnabled(true);
				add(board[row][col]);
			}
		}

	}
	
	public void clearBoard() {
		for (int row = 0; row < NUM_ROWS; ++row) {
			for (int col = 0; col < NUM_COLS; ++col) {
				board[row][col].setText("");
				add(board[row][col]);
			}
		}
	}
	
	public void displayBombFound() {
		String message = "Bomb Found!\nBANG!!";
		JOptionPane.showMessageDialog(null, message);
		
	}
	

	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("Inside of the Action Performed Method");
		JButton btnClicked = (JButton) e.getSource();
		if (btnClicked.getText().endsWith("")) { // Empty Button
			
		}
	}
	
}
