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
 * Purpose: The reponsibility of Card is to represent the general pokemon card
 */
public abstract class Card
{
	/** The names of the five rarities, from most common to rarest */
	public static final String[] rarityNames = {"Common", "Uncommon", "Rare", "Ultra Rare", "Secret Rare"};

	/** The chance of pulling each rarity for one card in a pack */
	public static final double[] rarityChances = {0.60, 0.25, 0.10, 0.04, 0.01};

	/** The price in coins of a card of each rarity, since the dataset has no prices */
	public static final double[] rarityPrices = {0.10, 0.25, 1.00, 5.00, 25.00};

	private final String name;
	private final int rarity;
	private final int year;
	private final String collection;
	private final URL imageURL;

	/**
	 * Creates a card
	 * @param name the card's name
	 * @param rarity the card's rarity, as a position in {@link #rarityNames} (0 is common)
	 * @param year the year the card came out
	 * @param collection the name of the card's collection
	 * @param imageURL the card's image url
	 */
	public Card(String name, int rarity, int year, String collection, URL imageURL)
	{
		super();
		this.name = name;
		this.rarity = rarity;
		this.year = year;
		this.collection = collection;
		this.imageURL = imageURL;
	}

	/**
	 * Gets the card's type, like "Fire" or "Trainer"
	 * @return the type
	 */
	public abstract String getType();

	/**
	 * @return the card's name
	 */
	public String getName()
	{
		return name;
	}

	/**
	 * @return the card's rarity as a position in {@link #rarityNames}
	 */
	public int getRarity()
	{
		return rarity;
	}

	/**
	 * @return the card's rarity as text, like "Ultra Rare"
	 */
	public String getRarityName()
	{
		return rarityNames[rarity];
	}

	/**
	 * @return the year the card's collection came out
	 */
	public int getYear()
	{
		return year;
	}

	/**
	 * @return the name of the card's collection
	 */
	public String getCollection()
	{
		return collection;
	}

	/**
	 * @return the card's price in coins, which depends on its rarity
	 */
	public double getPrice()
	{
		return rarityPrices[rarity];
	}

	/**
	 * @return the url of the card's image
	 */
	public URL getImageURL()
	{
		return imageURL;
	}
}
