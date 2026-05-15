package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Scoreboard extends JPanel {
	
	private JLabel playerNameLB, scoreTagLB, nameLB;
	
	private JPanel namePanel, scorePanel;
	
	public JLabel scoreLB;
	
	public Scoreboard(String name) {
		setLayout(new BorderLayout());
		namePanel = new JPanel(new GridLayout());
		namePanel.setBackground(Color.CYAN);
		
		playerNameLB = new JLabel("PLAYER NAME: ");
		playerNameLB.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
		
		nameLB = new JLabel(name);
		nameLB.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
		
		scorePanel = new JPanel(new GridLayout());
		scorePanel.setBackground(Color.GREEN);
		
		scoreTagLB = new JLabel("Score: ");
		scoreTagLB.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
		
		scoreLB = new JLabel("-----------");
		scoreLB.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
		
		
		namePanel.add(playerNameLB);
		namePanel.add(nameLB);
		scorePanel.add(scoreTagLB);
		scorePanel.add(scoreLB);
		
		add(namePanel, BorderLayout.NORTH);
		add(scorePanel, BorderLayout.SOUTH);
		
		
	}

}
