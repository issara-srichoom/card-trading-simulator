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