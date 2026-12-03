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

import java.awt.Image;
import java.net.URL;

/**
 * Purpose: The reponsibility of Card is to represent the general pokemon card
 */
public abstract class Card
{
	private String name;
	private String rarity;
	private int year;
	private String collection;
	private double price;
	private URL imageURL;
	/**
	 * Purpose: 
	 * @param name the card's name
	 * @param rarity how rare the card is
	 * @param year the year the card came out
	 * @param collection the name of the card's collection
	 * @param price the card's price
	 * @param image the card's image url
	 */
	public Card(String name, String rarity, int year, String collection,
			double price, URL imageURL)
	{
		super();
		this.name = name;
		this.rarity = rarity;
		this.year = year;
		this.collection = collection;
		this.price = price;
		this.imageURL = imageURL;
	}
}

	
	
