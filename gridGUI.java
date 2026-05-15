package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class gridGUI extends JFrame {

	private JPanel mainJP;
	private Grid gridOne;

	private gridBoardLayout boardLayout;
	private Scoreboard scoreOne;

	public gridGUI() {
		gridOne = new Grid();

		mainJP = new JPanel();
		mainJP.setLayout(new BorderLayout());

		boardLayout = new gridBoardLayout();
		scoreOne = new Scoreboard(boardLayout.askForName());

		mainJP.add(scoreOne, BorderLayout.NORTH);
		mainJP.add(boardLayout, BorderLayout.CENTER);

		add(mainJP);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Minesweeper");
		setSize(700, 700);
		
		
	}
	
	public gridGUI(int row, int col) {
		gridOne = new Grid(row,col);

		mainJP = new JPanel();
		mainJP.setLayout(new BorderLayout());

		boardLayout = new gridBoardLayout();
		scoreOne = new Scoreboard(boardLayout.askForName());

		mainJP.add(scoreOne, BorderLayout.NORTH);
		mainJP.add(boardLayout, BorderLayout.CENTER);

		add(mainJP);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Minesweeper");
		setSize(700, 700);
		
		
	}
	
	public gridGUI(int row, int col, int bombs) {
		gridOne = new Grid(row,col,bombs);

		mainJP = new JPanel();
		mainJP.setLayout(new BorderLayout());

		boardLayout = new gridBoardLayout();
		scoreOne = new Scoreboard(boardLayout.askForName());

		mainJP.add(scoreOne, BorderLayout.NORTH);
		mainJP.add(boardLayout, BorderLayout.CENTER);

		add(mainJP);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Minesweeper");
		setSize(700, 700);
		
		
	}

	public class gridBoardLayout extends JPanel implements ActionListener {

		private JButton[][] board;
		private int NUM_ROWS = gridOne.getNumRows();
		private int NUM_COLS = gridOne.getNumColumns();
		public String name;
		int scoreCounter;

		public gridBoardLayout() {
			super();
			setLayout(new GridLayout(NUM_ROWS, NUM_COLS));
			displayBoard();
			scoreCounter = 0;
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
					board[row][col].putClientProperty("row", row);
					board[row][col].putClientProperty("col", col);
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
			scoreCounter = 0;
			scoreOne.scoreLB.setText("--------");
		}

		public void displayBombFound() {
			String message = "Bomb Found!\nBANG!!";
			JOptionPane.showMessageDialog(null, message);

		}
		
		public void setUpNewGrid() {
			gridOne = new Grid();
		}
		
		public String askForName() {
			// This JOptionPane will appear on top of the 'frame'
	        JOptionPane.showMessageDialog(null, "Welcome to Minesweeper\n For CMP 168", "Information", JOptionPane.INFORMATION_MESSAGE);

	        // This JOptionPane will appear centered on the screen (no specific parent)
	        String name = JOptionPane.showInputDialog(null, "Please enter your name:", "Input Dialog", JOptionPane.QUESTION_MESSAGE);

	        if (name != null && !name.isEmpty()) {
	        	
	            System.out.println("User entered: " + name);
	        } else {
	            System.out.println("User cancelled or entered nothing.");
	        }
	        return name;
	    }
		

//		@Override
//		public void actionPerformed(ActionEvent e) {
//			// TODO Auto-generated method stub
//			
//		}
//	}
//
//		}
		
		
		@Override
		public void actionPerformed(ActionEvent e) {
			System.out.println("Inside of the Action Performed Method");
			JButton btnClicked = (JButton) e.getSource();
			if (btnClicked.getText().endsWith("")) { // Empty Button
				int row = (int) btnClicked.getClientProperty("row");
				int col = (int) btnClicked.getClientProperty("col");
				
				
				
				if (gridOne.isBombAtLocation(row, col)) {
					btnClicked.setText("B");
					btnClicked.setForeground(Color.RED);
					displayBombFound();
					clearBoard();
					setUpNewGrid();
					
				} else {
					int count = gridOne.getCountAtLocation(row, col);
					
					btnClicked.setText(String.valueOf(count));
					scoreCounter += count;
					scoreOne.scoreLB.setText("" + scoreCounter);
				}

			}
		}
	}
}
