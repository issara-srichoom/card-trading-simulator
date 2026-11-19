/**
* Lead Author(s):
* @author Productivity; student ID
* @author Full name; student ID
* <<Add additional lead authors here>>
*
* Other Contributors:
* Full name; student ID or contact information if not in class
* <<Add additional contributors (mentors, tutors, friends) here, with contact information>>
*
* References:
* Morelli, R., & Walde, R. (2016).
* Java, Java, Java: Object-Oriented Problem Solving
* https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
*
* <<Add more references here>>
*
* Version: 2026-11-18
*/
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
