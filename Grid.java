package gui;
import java.util.Random;

public class Grid {

	private boolean[][] bombGrid;
	private int[][] countGrid;
	private int numRows;
	private int numColumns;
	private int numBombs;

	public Grid() {
		this.numRows = 10;
		this.numColumns = 10;
		this.numBombs = 25;
		this.bombGrid = new boolean[10][10];
		this.countGrid = new int[10][10];
		createBombGrid();
		createCountGrid();
	}

	public Grid(int rows, int columns) {
		this.numRows = rows;
		this.numColumns = columns;
		this.numBombs = 25;
		this.bombGrid = new boolean[rows][columns];
		this.countGrid = new int[rows][columns];
		createBombGrid();
		createCountGrid();
	}

	public Grid(int rows, int columns, int numBombs) {
		this.numRows = rows;
		this.numColumns = columns;
		this.numBombs = numBombs;
		this.bombGrid = new boolean[rows][columns];
		this.countGrid = new int[rows][columns];
		createBombGrid();
		createCountGrid();
	}

	public int getNumRows() {
		return this.numRows;
	}

	public int getNumColumns() {
		return this.numColumns;
	}

	public int getNumBombs() {
		return this.numBombs;
	}

	public boolean[][] getBombGrid() {
		boolean[][] copy = new boolean[numRows][numColumns];
		for (int i = 0; i < numRows; ++i) {
			for (int j = 0; j < numColumns; ++j) {
				copy[i][j] = bombGrid[i][j];
			}
		}
		return copy;
	}

	public int[][] getCountGrid() {
		int[][] copy = new int[numRows][numColumns];
		for (int i = 0; i < numRows; ++i) {
			for (int j = 0; j < numColumns; ++j) {
				copy[i][j] = countGrid[i][j];
			}
		}
		return copy;
	}

	public boolean isBombAtLocation(int row, int column) {
		return bombGrid[row][column];
	}

	public int getCountAtLocation(int row, int column) {
		return countGrid[row][column];
	}

	public void createBombGrid() {
		Random rand = new Random();
		int bombTrueCount = numBombs;

		while (bombTrueCount > 0) {
			int tempRow = rand.nextInt(numRows);
			int tempColumns = rand.nextInt(numColumns);

			boolean tempElement = bombGrid[tempRow][tempColumns];
			if (tempElement == false) {
				bombGrid[tempRow][tempColumns] = true;
				bombTrueCount--;
			}
		}
	}

	public void createCountGrid() {
		for (int row = 0; row < numRows; ++row) {
			for (int column = 0; column < numColumns; ++column) {
				int cellCount = 0;
				if (bombGrid[row][column] == true) { // counts center
					cellCount++;
				}
				if (row - 1 >= 0) { // starts at the row after the first row
					if (bombGrid[row - 1][column] == true) { // count 1 for up
						cellCount++;
					}
				}
				if (row + 1 <= numRows - 1) { // stops at the row before the last row
					if (bombGrid[row + 1][column] == true) { // count 1 for down
						cellCount++;
					}
				}
				if (column - 1 >= 0) { // starts at the 2nd column
					if (bombGrid[row][column - 1] == true) { // count 1 to the left
						cellCount++;
					}
					if (row + 1 <= numRows - 1) {
						if (bombGrid[row + 1][column - 1] == true) { // count 1 to the left and down
							cellCount++;
						}
					}
					if (row - 1 >= 0) {
						if (bombGrid[row - 1][column - 1] == true) { // count 1 to the left and up
							cellCount++;
						}
					}
				}
				if (column + 1 <= numColumns - 1) { // stops at the column before the last
					if (bombGrid[row][column + 1] == true) { // counts 1 to the right
						cellCount++;
					}
					if (row + 1 <= numRows - 1) {
						if (bombGrid[row + 1][column + 1] == true) { // count 1 to the right and down
							cellCount++;
						}
					}
					if (row - 1 >= 0) {
						if (bombGrid[row - 1][column + 1] == true) { // count 1 to the right and up
							cellCount++;
						}
						
					}
					
				}
				countGrid[row][column] = cellCount;
			}
		}
	}
}
