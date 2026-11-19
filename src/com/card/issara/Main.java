package com.card.issara;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;

/**
 * Lead Author(s):
 * @author Issara Srichoom
 * 
 * 
 * References:
 * https://www.w3schools.com/java/java_files_read.asp
 * https://www.w3schools.com/java/java_files_write.asp
 * https://www.w3schools.com/java/java_files_create.asp
 * https://www.geeksforgeeks.org/java/introduction-to-java-swing/
 *  
 * Version/date: 
 * 11/15
 * 
**/


/**
 * 
 * Purpose: The reponsibility of Main is to display the GUI
 *
 */
public class Main extends JFrame
{
	private final JLabel coinsLabel;
	
	/**
	 * 
	 * Purpose: Creates the main window 
	 */
	public Main()
	{
		super("Card Simulator");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1000, 600);
		setLocationRelativeTo(null);
		setVisible(true);
		
		setLayout(new FlowLayout(FlowLayout.LEFT));
		coinsLabel = new JLabel("Coins : ???");
		coinsLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		
		add(coinsLabel);
	}
	
	public void setCoints(double coins)
	{
		coinsLabel.setText("Coins : " + coins);
	}
	
	/**
	 * 
	 * Purpose: Displays the main window 
	 */
	public static void main(String[] args)
	{
		SwingUtilities.invokeLater(() -> new Main().setVisible(true));
	}
	
}