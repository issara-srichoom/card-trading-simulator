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

import java.awt.CardLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

/**
 * Purpose: The reponsibility of GameController is to respond to the buttons the player
 * presses, change the player and tell the views to update.
 */
public class GameController
{
	/** The name of the shop screen */
	public static final String shopScreen = "SHOP";

	/** The name of the pack opening screen */
	public static final String openScreen = "OPEN";

	/** The name of the inventory screen */
	public static final String inventoryScreen = "INVENTORY";

	private final JFrame window;
	private final JPanel screens;
	private final Player player;
	private final CardHandler handler;
	private final ShopView shopView;
	private final OpenView openView;
	private final InventoryView inventoryView;
	private ArrayList<Card> openedCards = new ArrayList<>();
	private int openedIndex;

	/**
	 * Creates the controller and connects it to the buttons
	 * @param window the game window, which popups are shown over
	 * @param screens the panel that holds the three screens in a CardLayout
	 * @param player the player
	 * @param handler the cards and pack types
	 * @param shopView the shop screen
	 * @param openView the pack opening screen
	 * @param inventoryView the inventory screen
	 */
	public GameController(JFrame window, JPanel screens, Player player, CardHandler handler,
			ShopView shopView, OpenView openView, InventoryView inventoryView)
	{
		this.window = window;
		this.screens = screens;
		this.player = player;
		this.handler = handler;
		this.shopView = shopView;
		this.openView = openView;
		this.inventoryView = inventoryView;
		connectViews();
	}

	/**
	 * Fills in the screens and shows the shop
	 */
	public void start()
	{
		refreshViews();
		show(shopScreen);
	}

	/**
	 * Adds a listener to every button
	 */
	private void connectViews()
	{
		for (PackPanel panel : shopView.getPackPanels())
		{
			panel.getBuyButton().addActionListener(e -> buyPack(panel.getPack()));
			panel.getOpenButton().addActionListener(e -> openPack(panel.getPack()));
		}
		connectNavigation(shopView.getNavigationBar());
		connectNavigation(openView.getNavigationBar());
		connectNavigation(inventoryView.getNavigationBar());

		openView.getFlipButton().addActionListener(e -> openView.revealCard());
		openView.getCardPanel().addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseClicked(MouseEvent e)
			{
				openView.revealCard();
			}
		});
		openView.getNextButton().addActionListener(e -> nextCard());

		for (JToggleButton button : inventoryView.getSortButtons())
		{
			button.addActionListener(e -> inventoryView.refresh(player));
		}
		inventoryView.getSellButton().addActionListener(e -> sellSelectedCard());
	}

	/**
	 * Makes the Shop and Inventory buttons of a navigation bar change the screen
	 * @param bar the navigation bar
	 */
	private void connectNavigation(NavigationBar bar)
	{
		bar.getShopButton().addActionListener(e -> show(shopScreen));
		bar.getInventoryButton().addActionListener(e ->
		{
			inventoryView.refresh(player);
			show(inventoryScreen);
		});
	}

	/**
	 * Buys a pack, or shows a popup if the player cannot afford it
	 * @param pack the pack to buy
	 */
	private void buyPack(PackType pack)
	{
		try
		{
			player.buyPack(pack);
		}
		catch (InsufficentFundsException e)
		{
			JOptionPane.showMessageDialog(window, e.getMessage(), "Not enough coins",
					JOptionPane.WARNING_MESSAGE);
		}
		refreshViews();
	}

	/**
	 * Opens a stored pack and shows its first card
	 * @param pack the pack to open
	 */
	private void openPack(PackType pack)
	{
		openedCards = player.openPack(pack, handler.getAllCards());
		if (openedCards.isEmpty())
		{
			JOptionPane.showMessageDialog(window, "You do not own a " + pack.getName()
					+ " pack. Buy one first.", "No pack to open", JOptionPane.WARNING_MESSAGE);
			return;
		}
		openedIndex = 0;
		refreshViews();
		openView.showCard(openedCards.get(0), 1, openedCards.size());
		show(openScreen);
	}

	/**
	 * Shows the next card of the pack, or goes back to the shop after the last card
	 */
	private void nextCard()
	{
		if (openedIndex + 1 < openedCards.size())
		{
			openedIndex++;
			openView.showCard(openedCards.get(openedIndex), openedIndex + 1, openedCards.size());
		}
		else
		{
			openedCards = new ArrayList<>();
			openView.showNothing();
			show(shopScreen);
		}
	}

	/**
	 * Sells one copy of the card selected in the inventory
	 */
	private void sellSelectedCard()
	{
		Card card = inventoryView.getGridPanel().getSelectedCard();
		if (card != null)
		{
			player.sellCard(card);
			refreshViews();
		}
	}

	/**
	 * Updates every screen with the player's latest coins, packs and cards
	 */
	private void refreshViews()
	{
		shopView.refresh(player);
		openView.refresh(player);
		inventoryView.refresh(player);
	}

	/**
	 * Shows one of the three screens
	 * @param screen shopScreen, openScreen or inventoryScreen
	 */
	private void show(String screen)
	{
		((CardLayout) screens.getLayout()).show(screens, screen);
	}
}
