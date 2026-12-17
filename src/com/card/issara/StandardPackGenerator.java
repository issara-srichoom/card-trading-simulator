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
import java.util.Random;

/**
 * Purpose: The reponsibility of StandardPackGenerator is to make a pack of 10 cards with
 * the normal rarity chances and no guaranteed rare card.
 *
 * StandardPackGenerator is-a PackGenerator
 */
public class StandardPackGenerator implements PackGenerator
{
	private final Random random = new Random();

	@Override
	public ArrayList<Card> generatePack(ArrayList<Card> cards)
	{
		ArrayList<Card> pack = new ArrayList<>();
		addCards(pack, cards, cardsPerPack, 0);
		return pack;
	}

	/**
	 * Adds cards to a pack. Each card's rarity is rolled, but never below the minimum.
	 * @param pack the pack to add to
	 * @param cards every card that can be pulled
	 * @param count how many cards to add
	 * @param minimum the lowest rarity allowed for these cards (0 is common)
	 */
	protected void addCards(ArrayList<Card> pack, ArrayList<Card> cards, int count, int minimum)
	{
		for (int i = 0; i < count; i++)
		{
			pack.add(pickCard(cards, rollRarity(minimum)));
		}
	}

	/**
	 * Randomly chooses a rarity using the chances in Card, ignoring rarities below the minimum
	 * @param minimum the lowest rarity allowed
	 * @return the rarity that was rolled
	 */
	private int rollRarity(int minimum)
	{
		double total = 0;
		for (int r = minimum; r < Card.rarityChances.length; r++)
		{
			total += Card.rarityChances[r];
		}
		double roll = random.nextDouble() * total;
		double running = 0;
		for (int r = minimum; r < Card.rarityChances.length; r++)
		{
			running += Card.rarityChances[r];
			if (roll < running)
			{
				return r;
			}
		}
		return minimum;
	}

	/**
	 * Picks a random card of a rarity, or any random card if none have that rarity
	 * @param cards every card that can be pulled
	 * @param rarity the rarity wanted
	 * @return the chosen card
	 */
	private Card pickCard(ArrayList<Card> cards, int rarity)
	{
		ArrayList<Card> matches = new ArrayList<>();
		for (Card c : cards)
		{
			if (c.getRarity() == rarity)
			{
				matches.add(c);
			}
		}
		if (matches.isEmpty())
		{
			matches = cards;
		}
		return matches.get(random.nextInt(matches.size()));
	}
}
