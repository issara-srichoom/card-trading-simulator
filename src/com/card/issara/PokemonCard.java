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
 * Purpose: The reponsibility of PokemonCard is to represent a card of a Pokemon.
 *
 * PokemonCard is-a Card
 */
public class PokemonCard extends Card
{
	private final String pokemonType;

	/**
	 * Creates a Pokemon card
	 * @param name the card's name
	 * @param rarity the card's rarity, as a position in Card.rarityNames
	 * @param year the year the card came out
	 * @param collection the name of the card's collection
	 * @param imageURL the card's image url
	 * @param pokemonType the Pokemon's typing, like "Fire"
	 */
	public PokemonCard(String name, int rarity, int year, String collection,
			URL imageURL, String pokemonType)
	{
		super(name, rarity, year, collection, imageURL);
		this.pokemonType = pokemonType;
	}

	@Override
	public String getType()
	{
		return pokemonType;
	}
}
