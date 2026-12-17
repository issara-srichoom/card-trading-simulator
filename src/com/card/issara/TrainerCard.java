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

import java.net.URL;

/**
 * Purpose: The reponsibility of TrainerCard is to represent a trainer card.
 *
 * TrainerCard is-a Card
 */
public class TrainerCard extends Card
{
	private final String trainerType;

	/**
	 * Creates a trainer card
	 * @param name the card's name
	 * @param rarity the card's rarity, as a position in Card.rarityNames
	 * @param year the year the card came out
	 * @param collection the name of the card's collection
	 * @param imageURL the card's image url
	 * @param trainerType the kind of trainer card, like "Supporter"
	 */
	public TrainerCard(String name, int rarity, int year, String collection,
			URL imageURL, String trainerType)
	{
		super(name, rarity, year, collection, imageURL);
		this.trainerType = trainerType;
	}

	/**
	 * @return the kind of trainer card
	 */
	public String getTrainerType()
	{
		return trainerType;
	}

	@Override
	public String getType()
	{
		return "Trainer";
	}
}
