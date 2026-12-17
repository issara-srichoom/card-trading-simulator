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
import java.io.IOException;
import java.io.Reader;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Purpose: The reponsibility of Main is to create the window, the model classes, the three views
 * and the controller, and to switch between the screens.
 */
public class Main extends JFrame
{
	/**
	 * Creates the main window
	 * @param handler the handler that already loaded the cards and packs
	 */
	public Main(CardHandler handler)
	{
		super("Card Simulator");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1000, 700);
		setLocationRelativeTo(null);

		Player player = new Player();
		ShopView shopView = new ShopView(handler.getPackTypes());
		OpenView openView = new OpenView();
		InventoryView inventoryView = new InventoryView();

		JPanel screens = new JPanel(new CardLayout());
		screens.add(shopView, GameController.shopScreen);
		screens.add(openView, GameController.openScreen);
		screens.add(inventoryView, GameController.inventoryScreen);
		add(screens);

		GameController controller = new GameController(this, screens, player, handler,
				shopView, openView, inventoryView);
		controller.start();
	}

	/**
	 * Loads the data files and displays the main window
	 * @param args not used
	 */
	public static void main(String[] args)
	{
		CardHandler handler = new CardHandler();
		try
		{
			try (Reader cards = CardHandler.openResource("pokemon-cards.csv");
					Reader years = CardHandler.openResource("setYears.txt"))
			{
				handler.loadCards(cards, years);
			}
		}
		catch (IOException e)
		{
			JOptionPane.showMessageDialog(null, e.getMessage(), "Could not load the game data",
					JOptionPane.ERROR_MESSAGE);
			return;
		}
		SwingUtilities.invokeLater(() -> new Main(handler).setVisible(true));
	}
}
