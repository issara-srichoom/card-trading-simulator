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

	
	
