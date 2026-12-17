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
import java.awt.GridLayout;
import java.net.URL;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

/**
 * Purpose: The reponsibility of ShopView is to show the shop screen, with one PackPanel for each
 * pack type, the coins at the top and the navigation bar at the bottom.
 */
public class ShopView extends JPanel
{
	private final CoinsPanel coinsPanel = new CoinsPanel();
	private final NavigationBar navigationBar = new NavigationBar();
	private final ArrayList<PackPanel> packPanels = new ArrayList<>();

	/**
	 * Creates the shop screen
	 * @param packs the pack types to sell
	 */
	public ShopView(ArrayList<PackType> packs)
	{
		super(new BorderLayout());

		JPanel middle = new JPanel(new GridLayout(1, 3, 40, 0));
		for (PackType pack : packs)
		{
			PackPanel panel = new PackPanel(pack, loadIcon(pack.getName()));
			packPanels.add(panel);
			middle.add(panel);
		}

		add(coinsPanel, BorderLayout.NORTH);
		add(middle, BorderLayout.CENTER);
		add(navigationBar, BorderLayout.SOUTH);
	}

	/**
	 * Finds the picture for a pack
	 * @param packName the pack's name
	 * @return the picture, or null if there is none
	 */
	private ImageIcon loadIcon(String packName)
	{
		String file = "Surge.png";
		if (packName.equals("Premium"))
		{
			file = "Phan.png";
		}
		else if (packName.equals("Ultra Premium"))
		{
			file = "Destin.png";
		}
		URL url = getClass().getResource("/com/card/issara/Images/" + file);
		return url == null ? null : new ImageIcon(url);
	}

	/**
	 * Updates everything that depends on the player
	 * @param player the player
	 */
	public void refresh(Player player)
	{
		coinsPanel.setCoins(player.getCoins());
		navigationBar.setPacksOpened(player.getPacksOpened());
		for (PackPanel panel : packPanels)
		{
			panel.setOwned(player.getPackCount(panel.getPack()));
		}
	}

	/**
	 * @return the pack panels, in the order the packs were given
	 */
	public ArrayList<PackPanel> getPackPanels()
	{
		return packPanels;
	}

	/**
	 * @return this screen's navigation bar
	 */
	public NavigationBar getNavigationBar()
	{
		return navigationBar;
	}
}
