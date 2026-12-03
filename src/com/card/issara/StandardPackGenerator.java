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
* Version: 2026-12-02
*/
package com.card.issara;

import java.util.ArrayList;
import java.util.Random;

/**
 * Purpose: The reponsibility of StandardPackGenerator is ...
 *
 * StandardPackGenerator is-a ...
 * StandardPackGenerator is ...
 */
public class StandardPackGenerator implements PackGenerator
{
	private final Random random;
	
	public StandardPackGenerator()
	{
		random = new Random();
	}
	
	@Override
	public ArrayList<Card> generatePack(ArrayList<Card> cards)
	{
		ArrayList<Card> pack = new ArrayList<Card>();
		
		
		
		return pack;
	}
	
}
