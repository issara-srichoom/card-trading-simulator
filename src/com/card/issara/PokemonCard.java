/**
 * Lead Author(s):
 * @author Issara Srichoom
 * 
 * 
 * References:
 * https://www.w3schools.com/java/java_files_read.asp
 * https://www.w3schools.com/java/java_files_write.asp
 * https://www.w3schools.com/java/java_files_create.asp
 * https://www.geeksforgeeks.org/java/introduction-to-java-swing/
 *  
 * Version/date: 
 * 11/18
 * 
**/
package com.card.issara;

import java.net.URL;

/**
 * Purpose: The reponsibility of PokemonCard is to represent a PokemonCard
 *
 * PokemonCard is-a Card
 */
public class PokemonCard extends Card
{
	private String pokemonType;
	
	/**
	 * Purpose: 
	 * @param name the card's name
	 * @param rarity how rare the card is
	 * @param year the year the card came out
	 * @param collection the name of the card's collection
	 * @param price the card's price
	 * @param image the card's image url
	 * @param pokemonType the pokemon's type
	 */
	public PokemonCard(String name, String rarity, int year, String collection,
			double price, URL imageURL, String pokemonType)
	{
		super(name, rarity, year, collection, price, imageURL);
		this.pokemonType = pokemonType;
	}
	
}
