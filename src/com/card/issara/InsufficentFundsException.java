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
* Version: 2026-12-09
*/
package com.card.issara;

/**
 * The reponsibility of InsufficentFundsException is to be thrown when something costs too much coins.
 *
 * InsufficentFundsException is-a Exception
 */
public class InsufficentFundsException extends Exception
{
	/**
	 * 
	 * Creates an exception that sends a message to the player
	 * @param message what went wrong
	 */
	public InsufficentFundsException(String message)
	{
		super(message);
	}

}
