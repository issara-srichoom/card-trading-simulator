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

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Purpose: The reponsibility of PackPanel is to draw one pack with its image, name, price and
 * Buy and Open buttons. The shop uses one PackPanel for each pack type.
 */
public class PackPanel extends JPanel
{
	private final PackType pack;
	private final JButton buyButton;
	private final JButton openButton;

	/**
	 * Creates the panel for a pack
	 * @param pack the pack to show
	 * @param icon the pack's picture, or null to show none
	 */
	public PackPanel(PackType pack, ImageIcon icon)
	{
		super(new BorderLayout(0, 10));
		this.pack = pack;

		JLabel nameLabel = new JLabel(pack.getName() + " Pack", JLabel.CENTER);

		JPanel pictureBox = new JPanel(new FlowLayout(FlowLayout.CENTER));
		if (icon != null)
		{
			pictureBox.add(new JLabel(icon));
		}

		buyButton = new JButton(String.format("Buy (%.0f)", pack.getPrice()));
		openButton = new JButton("Open (0x Owned)");
		JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 0, 10));
		buttonPanel.add(buyButton);
		buttonPanel.add(openButton);

		setBorder(BorderFactory.createEmptyBorder(0, 70, 0, 70));
		add(nameLabel, BorderLayout.NORTH);
		add(pictureBox, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
	}

	/**
	 * Changes how many unopened packs of this type the player owns
	 * @param owned the number of packs
	 */
	public void setOwned(int owned)
	{
		openButton.setText("Open (" + owned + "x Owned)");
	}

	/**
	 * @return the pack this panel shows
	 */
	public PackType getPack()
	{
		return pack;
	}

	/**
	 * @return the Buy button
	 */
	public JButton getBuyButton()
	{
		return buyButton;
	}

	/**
	 * @return the Open button
	 */
	public JButton getOpenButton()
	{
		return openButton;
	}
}
