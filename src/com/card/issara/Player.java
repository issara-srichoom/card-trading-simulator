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

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Purpose: The reponsibility of Player is to track the coins and stored packs, and to buy
 * packs, open packs and sell cards.
 */
public class Player
{
	private double coins = 250;
	private int packsOpened;
	private final HashMap<PackType, Integer> storedPacks = new HashMap<>();
	private final Inventory inventory = new Inventory();

	/**
	 * Buys a pack and stores it
	 * @param pack the pack to buy
	 * @throws InsufficentFundsException if the player cannot afford the pack
	 */
	public void buyPack(PackType pack) throws InsufficentFundsException
	{
		if (coins < pack.getPrice())
		{
			double difference = pack.getPrice() - coins;
			throw new InsufficentFundsException(String.format("You are short by %.2f coins", difference));
		}
		coins -= pack.getPrice();
		storedPacks.merge(pack, 1, Integer::sum);
	}

	/**
	 * Opens a stored pack and puts its cards in the inventory
	 * @param pack the pack to open
	 * @param allCards every card the pack can be made from
	 * @return the cards from the pack, or an empty list if the player has no such pack
	 */
	public ArrayList<Card> openPack(PackType pack, ArrayList<Card> allCards)
	{
		int count = getPackCount(pack);
		if (count == 0)
		{
			return new ArrayList<>();
		}
		ArrayList<Card> cards = pack.getGenerator().generatePack(allCards);
		storedPacks.put(pack, count - 1);
		inventory.addCards(cards);
		packsOpened++;
		return cards;
	}

	/**
	 * Sells one copy of a card for its price
	 * @param card the card to sell
	 */
	public void sellCard(Card card)
	{
		if (inventory.getCount(card) > 0)
		{
			inventory.removeOne(card);
			coins += card.getPrice();
		}
	}

	/**
	 * @return the coins the player has
	 */
	public double getCoins()
	{
		return coins;
	}

	/**
	 * @return how many packs the player has opened
	 */
	public int getPacksOpened()
	{
		return packsOpened;
	}

	/**
	 * @return the player's inventory
	 */
	public Inventory getInventory()
	{
		return inventory;
	}

	/**
	 * @param pack the pack type to look up
	 * @return how many unopened packs of this type the player has
	 */
	public int getPackCount(PackType pack)
	{
		return storedPacks.getOrDefault(pack, 0);
	}
}
