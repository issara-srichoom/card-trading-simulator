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
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/**
 * Purpose: The reponsibility of Inventory is to store each owned card and how many copies
 * of it the player has, and to return the cards as a sorted grid.
 */
public class Inventory
{
	/** How many cards are in each row of the grid */
	public static final int gridColumns = 5;

	/** The ways the grid can be sorted */
	public static final String[] sortNames = {"Rarity", "Year", "Type", "Collection"};

	private final HashMap<Card, Integer> owned = new HashMap<>();

	/**
	 * Adds one copy of each card in a list
	 * @param cards the cards to add
	 */
	public void addCards(ArrayList<Card> cards)
	{
		for (Card c : cards)
		{
			owned.merge(c, 1, Integer::sum);
		}
	}

	/**
	 * Removes one copy of a card, for example when it is sold. Does nothing if the card
	 * is not owned.
	 * @param card the card to remove
	 */
	public void removeOne(Card card)
	{
		int count = getCount(card);
		if (count <= 1)
		{
			owned.remove(card);
		}
		else
		{
			owned.put(card, count - 1);
		}
	}

	/**
	 * @param card the card to look up
	 * @return how many copies of the card are owned
	 */
	public int getCount(Card card)
	{
		return owned.getOrDefault(card, 0);
	}

	/**
	 * Gets the owned cards as a grid with {@link #gridColumns} columns. Empty spots at the
	 * end of the last row are null.
	 * @param sortName one of {@link #sortNames}
	 * @return the grid, row first
	 */
	public Card[][] getGrid(String sortName)
	{
		ArrayList<Card> cards = new ArrayList<>(owned.keySet());
		Collections.sort(cards, getComparator(sortName));
		int rows = (cards.size() + gridColumns - 1) / gridColumns;
		Card[][] grid = new Card[rows][gridColumns];
		for (int i = 0; i < cards.size(); i++)
		{
			grid[i / gridColumns][i % gridColumns] = cards.get(i);
		}
		return grid;
	}

	/**
	 * Chooses how two cards are ordered for a sort
	 * @param sortName one of {@link #sortNames}
	 * @return the comparator for that sort
	 */
	private Comparator<Card> getComparator(String sortName)
	{
		Comparator<Card> byName = Comparator.comparing(Card::getName);
		if (sortName.equals("Rarity"))
		{
			return Comparator.comparingInt(Card::getRarity).reversed().thenComparing(byName);
		}
		if (sortName.equals("Year"))
		{
			return Comparator.comparingInt(Card::getYear).thenComparing(byName);
		}
		if (sortName.equals("Type"))
		{
			return Comparator.comparing(Card::getType).thenComparing(byName);
		}
		return Comparator.comparing(Card::getCollection).thenComparing(byName);
	}
}
