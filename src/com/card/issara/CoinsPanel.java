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
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Purpose: The reponsibility of CoinsPanel is to show the player's coins in a bordered label
 * at the top left. Every screen uses its own CoinsPanel.
 */
public class CoinsPanel extends JPanel
{
	private final JLabel coinsLabel;

	/**
	 * Creates the panel showing 0 coins
	 */
	public CoinsPanel()
	{
		super(new FlowLayout(FlowLayout.LEFT));
		coinsLabel = new JLabel("Coins : 0.00");
		coinsLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		add(coinsLabel);
	}

	/**
	 * Changes the coins that are shown
	 * @param coins the player's coins
	 */
	public void setCoins(double coins)
	{
		coinsLabel.setText(String.format("Coins : %.2f", coins));
	}
}
