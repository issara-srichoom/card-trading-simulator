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

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Purpose: The reponsibility of CardHandler is to read the cards and set years from text
 * files and to hold the cards and the types of pack.
 */
public class CardHandler
{
	private static final Pattern typePattern = Pattern.compile("of type (\\w+)");
	private static final Pattern rarityPattern =
			Pattern.compile("of rarity (.+?)(?: evolved from .*?)? from the set");

	private final ArrayList<Card> allCards = new ArrayList<>();
	private final ArrayList<PackType> packTypes = new ArrayList<>();

	/**
	 * Creates the three types of pack
	 */
	public CardHandler()
	{
		packTypes.add(new PackType("Standard", 5, new StandardPackGenerator()));
		packTypes.add(new PackType("Premium", 10, new PremiumPackGenerator()));
		packTypes.add(new PackType("Ultra Premium", 25, new UltraPremiumPackGenerator()));
	}

	/**
	 * Opens a text file that is stored next to the compiled classes (the src folder in Eclipse)
	 * @param name the file name, like "setYears.txt"
	 * @return a reader for the file
	 * @throws FileNotFoundException if the file is not there
	 */
	public static Reader openResource(String name) throws FileNotFoundException
	{
		InputStream in = CardHandler.class.getResourceAsStream("/" + name);
		if (in == null)
		{
			throw new FileNotFoundException(name + " was not found. Check that it is in the src folder.");
		}
		return new InputStreamReader(in);
	}

	/**
	 * Loads every usable card from the dataset. Lines that are bad, or that are for a card
	 * the game does not use, are skipped.
	 * @param csv the card dataset, with a header row
	 * @param years the set years file with lines like Base Set,1999
	 * @throws IOException if either file cannot be read
	 */
	public void loadCards(Reader csv, Reader years) throws IOException
	{
		HashMap<String, Integer> setYears = loadSetYears(years);
		allCards.clear();
		BufferedReader in = new BufferedReader(csv);
		in.readLine(); // skip the header row
		String line;
		while ((line = in.readLine()) != null)
		{
			Card card = parseCard(line, setYears);
			if (card != null)
			{
				allCards.add(card);
			}
		}
		in.close();
	}

	/**
	 * Turns one line of the dataset into a card
	 * @param line a line with the columns id,image_url,caption,name,hp,set_name
	 * @param setYears the year of each collection
	 * @return the card, or null if the line is bad or the card's rarity is not used by the game
	 */
	private Card parseCard(String line, HashMap<String, Integer> setYears)
	{
		ArrayList<String> fields = splitCsvLine(line);
		if (fields.size() < 6)
		{
			return null;
		}
		String caption = fields.get(2);
		String pokemonType = find(typePattern, caption);
		int rarity = rarityFromDataset(find(rarityPattern, caption));
		if (pokemonType == null || rarity < 0)
		{
			return null;
		}
		try
		{
			URL imageURL = new URL(fields.get(1));
			String collection = fields.get(5);
			int year = setYears.getOrDefault(collection, 0);
			return new PokemonCard(fields.get(3), rarity, year, collection, imageURL, pokemonType);
		}
		catch (MalformedURLException e)
		{
			return null;
		}
	}

	/**
	 * Turns the dataset's rarity name (like "Rare Holo GX") into one of the five rarities
	 * @param text the rarity text from the dataset
	 * @return a position in Card.rarityNames, or -1 if the game does not use it (like Promo)
	 */
	private static int rarityFromDataset(String text)
	{
		if (text == null)
		{
			return -1;
		}
		ArrayList<String> words = new ArrayList<>(java.util.Arrays.asList(text.toLowerCase().split(" ")));
		if (text.equalsIgnoreCase("common"))
		{
			return 0;
		}
		if (text.equalsIgnoreCase("uncommon"))
		{
			return 1;
		}
		String[] secretWords = {"secret", "rainbow", "shiny", "shining"};
		String[] ultraWords = {"ultra", "ex", "gx", "v", "vmax", "vstar", "star", "prism",
				"lv.x", "legend", "radiant", "gallery"};
		for (String word : secretWords)
		{
			if (words.contains(word))
			{
				return 4;
			}
		}
		for (String word : ultraWords)
		{
			if (words.contains(word))
			{
				return 3;
			}
		}
		return words.get(0).equals("rare") ? 2 : -1;
	}

	/**
	 * Splits one CSV line into its values, keeping commas that are inside quotes
	 * @param line one line of the file
	 * @return the values in order
	 */
	static ArrayList<String> splitCsvLine(String line)
	{
		ArrayList<String> fields = new ArrayList<>();
		StringBuilder current = new StringBuilder();
		boolean inQuotes = false;
		for (int i = 0; i < line.length(); i++)
		{
			char c = line.charAt(i);
			if (inQuotes)
			{
				if (c == '"')
				{
					if (i + 1 < line.length() && line.charAt(i + 1) == '"')
					{
						current.append('"');
						i++;
					}
					else
					{
						inQuotes = false;
					}
				}
				else
				{
					current.append(c);
				}
			}
			else if (c == '"')
			{
				inQuotes = true;
			}
			else if (c == ',')
			{
				fields.add(current.toString());
				current.setLength(0);
			}
			else
			{
				current.append(c);
			}
		}
		fields.add(current.toString());
		return fields;
	}

	/**
	 * Finds the first match of a pattern in some text
	 * @param pattern a pattern with one group
	 * @param text the text to search
	 * @return the group's text, or null if there was no match
	 */
	private static String find(Pattern pattern, String text)
	{
		Matcher m = pattern.matcher(text);
		return m.find() ? m.group(1).trim() : null;
	}

	/**
	 * Reads the year each collection came out
	 * @param reader the set years file, with lines like Base Set,1999
	 * @return a map from collection name to year
	 * @throws IOException if the file cannot be read
	 */
	private HashMap<String, Integer> loadSetYears(Reader reader) throws IOException
	{
		HashMap<String, Integer> years = new HashMap<>();
		BufferedReader in = new BufferedReader(reader);
		String line;
		while ((line = in.readLine()) != null)
		{
			int comma = line.lastIndexOf(',');
			if (line.startsWith("#") || comma < 0)
			{
				continue;
			}
			try
			{
				years.put(line.substring(0, comma).trim(), Integer.parseInt(line.substring(comma + 1).trim()));
			}
			catch (NumberFormatException e)
			{
				System.out.println("Skipping year line: " + line);
			}
		}
		in.close();
		return years;
	}

	/**
	 * @return every card that was read from the dataset
	 */
	public ArrayList<Card> getAllCards()
	{
		return allCards;
	}

	/**
	 * @return the three types of pack that can be bought
	 */
	public ArrayList<PackType> getPackTypes()
	{
		return packTypes;
	}
}
