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

/**
 * Purpose: The reponsibility of PackGenerator is ...
 *
 * PackGenerator is-a ...
 * PackGenerator is ...
 */
public interface PackGenerator
{
	int cardsPerPack = 10;
	
	public ArrayList<Card> generatePack(ArrayList<Card> cards);
}
