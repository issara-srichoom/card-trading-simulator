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
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToggleButton;

/**
 * Purpose: The reponsibility of InventoryView is to show the inventory screen: the coins and the
 * sort buttons at the top, the grid of owned cards on the left, a big view of the selected card
 * with its details and a Sell button on the right, and the navigation bar at the bottom.
 */
public class InventoryView extends JPanel
{
	private final CoinsPanel coinsPanel = new CoinsPanel();
	private final NavigationBar navigationBar = new NavigationBar();
	private final ArrayList<JToggleButton> sortButtons = new ArrayList<>();
	private final CardGridPanel gridPanel = new CardGridPanel();

	private final JLabel nameLabel = new JLabel(" ", JLabel.CENTER);
	private final CardPanel bigCard = new CardPanel(240, 336);
	private final JLabel ownedLabel = new JLabel(" ", JLabel.CENTER);
	private final JLabel rarityLabel = new JLabel(" ");
	private final JLabel yearLabel = new JLabel(" ");
	private final JLabel typeLabel = new JLabel(" ");
	private final JLabel collectionLabel = new JLabel(" ");
	private final JButton sellButton = new JButton();

	private Inventory inventory;

	/**
	 * Creates the inventory screen
	 */
	public InventoryView()
	{
		super(new BorderLayout());

		// top left: coins and the sort buttons
		JPanel sortRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
		sortRow.add(coinsPanel);
		ButtonGroup group = new ButtonGroup();
		for (String name : Inventory.sortNames)
		{
			JToggleButton button = new JToggleButton(name);
			group.add(button);
			sortRow.add(button);
			sortButtons.add(button);
		}
		sortButtons.get(sortButtons.size() - 1).setSelected(true); // Collection

		// left: the card grid
		JScrollPane scroll = new JScrollPane(gridPanel);
		scroll.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
		scroll.getVerticalScrollBar().setUnitIncrement(24);
		JPanel left = new JPanel(new BorderLayout());
		left.add(sortRow, BorderLayout.NORTH);
		left.add(scroll, BorderLayout.CENTER);

		// right: the selected card
		JPanel bigCardHolder = new JPanel(new GridBagLayout());
		bigCardHolder.add(bigCard);

		// the name sits above the card and the copies owned below it
		JPanel cardArea = new JPanel(new BorderLayout());
		cardArea.add(nameLabel, BorderLayout.NORTH);
		cardArea.add(bigCardHolder, BorderLayout.CENTER);
		cardArea.add(ownedLabel, BorderLayout.SOUTH);

		JPanel details = new JPanel(new GridLayout(4, 1));
		details.add(rarityLabel);
		details.add(yearLabel);
		details.add(typeLabel);
		details.add(collectionLabel);
		sellButton.setPreferredSize(new Dimension(150, 70));
		JPanel sellRow = new JPanel(new BorderLayout(20, 0));
		sellRow.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
		sellRow.add(details, BorderLayout.CENTER);
		sellRow.add(sellButton, BorderLayout.EAST);

		JPanel right = new JPanel(new BorderLayout());
		right.setPreferredSize(new Dimension(340, 0));
		right.setBorder(BorderFactory.createMatteBorder(0, 3, 0, 0, Color.BLACK));
		right.add(cardArea, BorderLayout.CENTER);
		right.add(sellRow, BorderLayout.SOUTH);

		add(left, BorderLayout.CENTER);
		add(right, BorderLayout.EAST);
		add(navigationBar, BorderLayout.SOUTH);

		gridPanel.setSelectionListener(this::updateSelection);
		updateSelection();
	}

	/**
	 * Updates the big card, the details and the Sell button for the selected card
	 */
	private void updateSelection()
	{
		Card card = gridPanel.getSelectedCard();
		if (card == null)
		{
			nameLabel.setText("Click a card to select it");
			bigCard.setCard(null, true);
			ownedLabel.setText(" ");
			rarityLabel.setText("Rarity");
			yearLabel.setText("Year");
			typeLabel.setText("Type");
			collectionLabel.setText("Collection");
			sellButton.setText("<html><center><font size=+2>Sell</font><br>(0 coins)</center></html>");
			sellButton.setEnabled(false);
			return;
		}
		nameLabel.setText(card.getName());
		bigCard.setCard(card, true);
		int owned = inventory == null ? 0 : inventory.getCount(card);
		ownedLabel.setText(owned + "x Owned");
		rarityLabel.setText(card.getRarityName());
		yearLabel.setText(String.valueOf(card.getYear()));
		typeLabel.setText(card.getType());
		collectionLabel.setText(card.getCollection());
		sellButton.setText(String.format("<html><center><font size=+2>Sell</font><br>(%.2f coins)</center></html>",
				card.getPrice()));
		sellButton.setEnabled(true);
	}

	/**
	 * Updates everything that depends on the player
	 * @param player the player
	 */
	public void refresh(Player player)
	{
		coinsPanel.setCoins(player.getCoins());
		navigationBar.setPacksOpened(player.getPacksOpened());
		inventory = player.getInventory();
		gridPanel.setGrid(inventory.getGrid(getSelectedSort()), inventory);
		updateSelection();
	}

	/**
	 * @return the name of the sort the player chose, one of Inventory.sortNames
	 */
	public String getSelectedSort()
	{
		for (JToggleButton button : sortButtons)
		{
			if (button.isSelected())
			{
				return button.getText();
			}
		}
		return "Collection";
	}

	/**
	 * @return the sort buttons
	 */
	public ArrayList<JToggleButton> getSortButtons()
	{
		return sortButtons;
	}

	/**
	 * @return the card grid
	 */
	public CardGridPanel getGridPanel()
	{
		return gridPanel;
	}

	/**
	 * @return the Sell button
	 */
	public JButton getSellButton()
	{
		return sellButton;
	}

	/**
	 * @return this screen's navigation bar
	 */
	public NavigationBar getNavigationBar()
	{
		return navigationBar;
	}
}
