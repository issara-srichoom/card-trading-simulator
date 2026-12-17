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
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Purpose: The reponsibility of OpenView is to show the cards from an opened pack one at a
 * time, face down until the player flips them.
 *
 * OpenView is-a JPanel
 */
public class OpenView extends JPanel
{
	private final CoinsPanel coinsPanel = new CoinsPanel();
	private final NavigationBar navigationBar = new NavigationBar();
	private final CardPanel cardPanel = new CardPanel(260, 364);
	private final JLabel counterLabel = new JLabel("", JLabel.CENTER);
	private final JLabel infoLabel = new JLabel("", JLabel.CENTER);
	private final JButton flipButton = new JButton("Flip");
	private final JButton nextButton = new JButton("Next");

	/**
	 * Creates the screen with no pack open
	 */
	public OpenView()
	{
		super(new BorderLayout());
		JPanel cardHolder = new JPanel(new GridBagLayout());
		cardHolder.add(cardPanel);

		JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 5));
		buttonRow.add(flipButton);
		buttonRow.add(nextButton);

		JPanel controls = new JPanel(new GridLayout(3, 1));
		controls.add(counterLabel);
		controls.add(infoLabel);
		controls.add(buttonRow);

		JPanel middle = new JPanel(new BorderLayout());
		middle.add(cardHolder, BorderLayout.CENTER);
		middle.add(controls, BorderLayout.SOUTH);

		add(coinsPanel, BorderLayout.NORTH);
		add(middle, BorderLayout.CENTER);
		add(navigationBar, BorderLayout.SOUTH);
		showNothing();
	}

	/**
	 * Shows the empty screen, for when no pack is being opened
	 */
	public void showNothing()
	{
		cardPanel.setCard(null, false);
		counterLabel.setText("No pack is open. Buy a pack in the shop and press Open.");
		infoLabel.setText(" ");
		flipButton.setEnabled(false);
		nextButton.setEnabled(false);
	}

	/**
	 * Shows the next card face down
	 * @param card the card to show
	 * @param number the card's position in the pack, starting at 1
	 * @param total how many cards are in the pack
	 */
	public void showCard(Card card, int number, int total)
	{
		cardPanel.setCard(card, false);
		counterLabel.setText("Card " + number + " of " + total);
		infoLabel.setText("Press Flip or click the card to reveal it");
		flipButton.setEnabled(true);
		nextButton.setEnabled(false);
		nextButton.setText(number == total ? "Finish" : "Next");
	}

	/**
	 * Turns the card face up and shows its details
	 */
	public void revealCard()
	{
		Card card = cardPanel.getCard();
		if (card == null || cardPanel.isFaceUp())
		{
			return;
		}
		cardPanel.reveal();
		infoLabel.setText(String.format("%s | %s | %s | %.2f coins", card.getName(),
				card.getRarityName(), card.getType(), card.getPrice()));
		flipButton.setEnabled(false);
		nextButton.setEnabled(true);
	}

	/**
	 * Updates the coins and packs opened that are shown
	 * @param player the player to show
	 */
	public void refresh(Player player)
	{
		coinsPanel.setCoins(player.getCoins());
		navigationBar.setPacksOpened(player.getPacksOpened());
	}

	/**
	 * @return the card panel, so a click on the card can flip it
	 */
	public CardPanel getCardPanel()
	{
		return cardPanel;
	}

	/**
	 * @return the Flip button
	 */
	public JButton getFlipButton()
	{
		return flipButton;
	}

	/**
	 * @return the Next button
	 */
	public JButton getNextButton()
	{
		return nextButton;
	}

	/**
	 * @return the navigation bar at the bottom
	 */
	public NavigationBar getNavigationBar()
	{
		return navigationBar;
	}
}
