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

/**
 * Purpose: The reponsibility of PackType is to store a pack's name, price and generator.
 */
public class PackType
{
	private final String name;
	private final double price;
	private final PackGenerator generator;

	/**
	 * Creates a pack type
	 * @param name the pack's name, like "Standard"
	 * @param price the pack's price in coins
	 * @param generator the generator that fills the pack
	 */
	public PackType(String name, double price, PackGenerator generator)
	{
		this.name = name;
		this.price = price;
		this.generator = generator;
	}

	/**
	 * @return the pack's name
	 */
	public String getName()
	{
		return name;
	}

	/**
	 * @return the pack's price in coins
	 */
	public double getPrice()
	{
		return price;
	}

	/**
	 * @return the generator used to fill the pack
	 */
	public PackGenerator getGenerator()
	{
		return generator;
	}

	@Override
	public String toString()
	{
		return name + " (" + price + " coins)";
	}
}
