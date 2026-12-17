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

/**
 * Purpose: The reponsibility of PremiumPackGenerator is to make a pack of 10 cards with
 * 1 guaranteed rare card.
 *
 * PremiumPackGenerator is-a StandardPackGenerator
 */
public class PremiumPackGenerator extends StandardPackGenerator
{
	@Override
	public ArrayList<Card> generatePack(ArrayList<Card> cards)
	{
		ArrayList<Card> pack = new ArrayList<>();
		addCards(pack, cards, cardsPerPack - 1, 0);
		addCards(pack, cards, 1, 2);
		return pack;
	}
}
