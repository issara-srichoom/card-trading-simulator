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
 * Purpose: The reponsibility of PackGenerator is to make a pack of cards.
 */
public interface PackGenerator
{
	/** How many cards are in a pack */
	int cardsPerPack = 10;

	/**
	 * Makes one pack
	 * @param cards every card the pack can be made from
	 * @return the cards in the pack
	 */
	ArrayList<Card> generatePack(ArrayList<Card> cards);
}
