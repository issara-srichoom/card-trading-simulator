/**
 * Lead Author(s):
 * @author Issara Srichoom
 *
 * References:
 * https://www.w3schools.com/java/java_files_read.asp
 * https://www.geeksforgeeks.org/java/introduction-to-java-swing/
 * https://www.geeksforgeeks.org/java/java-joptionpane/
 *
 * Version/date:
 * 2026-12-16
 */
package com.card.issara;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Purpose: The reponsibility of NavigationBar is to show the bottom bar with the packs opened
 * and the Shop and Inventory buttons. Every screen uses its own NavigationBar.
 */
public class NavigationBar extends JPanel
{
	private final JLabel packsOpenedLabel;
	private final JButton shopButton;
	private final JButton inventoryButton;

	/**
	 * Creates the bottom bar
	 */
	public NavigationBar()
	{
		super(new FlowLayout(FlowLayout.CENTER, 100, 20));
		setBorder(BorderFactory.createMatteBorder(3, 0, 0, 0, Color.BLACK));
		packsOpenedLabel = new JLabel("Packs Opened : 0");
		shopButton = new JButton("Shop");
		inventoryButton = new JButton("Inventory");
		add(packsOpenedLabel);
		add(shopButton);
		add(inventoryButton);
	}

	/**
	 * Changes the packs opened that are shown
	 * @param packsOpened how many packs the player has opened
	 */
	public void setPacksOpened(int packsOpened)
	{
		packsOpenedLabel.setText("Packs Opened : " + packsOpened);
	}

	/**
	 * @return the button that goes to the shop
	 */
	public JButton getShopButton()
	{
		return shopButton;
	}

	/**
	 * @return the button that goes to the inventory
	 */
	public JButton getInventoryButton()
	{
		return inventoryButton;
	}
}
