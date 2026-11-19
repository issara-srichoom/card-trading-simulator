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
 * Purpose: The reponsibility of TrainerCard is to represent a trainer card
 *
 * TrainerCard is Card
 */
public class TrainerCard extends Card{

	
	private String trainerType;
	
	/**
	 * Purpose: 
	 * @param name the card's name
	 * @param rarity how rare the card is
	 * @param year the year the card came out
	 * @param collection the name of the card's collection
	 * @param price the card's price
	 * @param image the card's image url
	 * @param trainerType the type of trainer (item or support)
	 */
	public TrainerCard(String name, String rarity, int year, String collection,
			double price, URL imageURL, String trainerType)
	{
		super(name, rarity, year, collection, price, imageURL);
		
		this.trainerType = trainerType;
		
	}
}