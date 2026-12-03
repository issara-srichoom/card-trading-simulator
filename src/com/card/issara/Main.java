package com.card.issara;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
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
 * 11/18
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
	private final JLabel packsOpenedLabel;
	private final JButton shopButton;
	private final JButton inventoryButton;
	
	/**
	 * 
	 * Creates the main window 
	 */
	public Main()
	{
		super("Card Simulator");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1000, 600);
		setLocationRelativeTo(null);

		
		//TOP
		setLayout(new FlowLayout(FlowLayout.LEFT));
		coinsLabel = new JLabel("Coins : ???");
		coinsLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));		
		JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		topPanel.add(coinsLabel);
		add(topPanel, BorderLayout.NORTH);
		
		//MID
		JPanel shopPanel = new JPanel(new GridLayout(1,3,40,0));
		
		shopPanel.add(createPackPanel("Standard Pack", 5));
        shopPanel.add(createPackPanel("Premium Pack", 10));
        shopPanel.add(createPackPanel("Ultra Premium Pack", 25));
        add(shopPanel, BorderLayout.CENTER);
        
        //BOTTOM
        packsOpenedLabel = new JLabel("Packs Opened : 0");
        shopButton = new JButton("Shop");
        inventoryButton = new JButton("Inventory");
 
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 100, 20));
        bottomPanel.setBorder(BorderFactory.createMatteBorder(3, 0, 0, 0, Color.BLACK));
        bottomPanel.add(packsOpenedLabel);
        bottomPanel.add(shopButton);
        bottomPanel.add(inventoryButton);
        add(bottomPanel, BorderLayout.SOUTH);
        
		setVisible(true);
	}
	
	public void setCoints(double coins)
	{
		coinsLabel.setText("Coins : " + coins);
	}
	
	private JPanel createPackPanel(String name, int price)
	{
        JLabel nameLabel = new JLabel(name, JLabel.CENTER);
        JPanel pictureBox = new JPanel();
        pictureBox.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
 
        JButton buyButton = new JButton("Buy (" + price + ")");
        JButton openButton = new JButton("Open (0x Owned)");
        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        buttonPanel.add(buyButton);
        buttonPanel.add(openButton);
 
        JPanel packPanel = new JPanel(new BorderLayout(0, 10));
        packPanel.setBorder(BorderFactory.createEmptyBorder(0, 70, 0, 70));
        packPanel.add(nameLabel, BorderLayout.NORTH);
        packPanel.add(pictureBox, BorderLayout.CENTER);
        packPanel.add(buttonPanel, BorderLayout.SOUTH);
 
        return packPanel;
		
	}
	
	/**
	 * 
	 * Displays the main window 
	 */
	public static void main(String[] args)
	{
		SwingUtilities.invokeLater(() -> new Main().setVisible(true));
	}
	
}