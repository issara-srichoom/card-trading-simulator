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

import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

/**
 * Purpose: The reponsibility of CardGridPanel is to lay out the Card[][] from the Inventory as a
 * grid of CardPanels with the number of copies owned, and to remember which card is selected.
 */
public class CardGridPanel extends JPanel
{
	private static final int cellWidth = 110;
	private static final int cellHeight = 154;

	private Card selectedCard;
	private Runnable selectionListener;

	/**
	 * Creates an empty grid
	 */
	public CardGridPanel()
	{
		super(new GridLayout(0, Inventory.gridColumns, 8, 8));
	}

	/**
	 * Fills the grid
	 * @param grid the cards to show, row first, with null for empty spots
	 * @param inventory the inventory, used for the number of copies
	 */
	public void setGrid(Card[][] grid, Inventory inventory)
	{
		removeAll();
		boolean stillThere = false;
		for (Card[] row : grid)
		{
			for (Card card : row)
			{
				if (card == null)
				{
					JPanel empty = new JPanel();
					empty.setOpaque(false);
					add(empty);
					continue;
				}
				CardPanel panel = new CardPanel(cellWidth, cellHeight);
				panel.setCard(card, true);
				panel.setCount(inventory.getCount(card));
				if (card == selectedCard)
				{
					panel.setSelected(true);
					stillThere = true;
				}
				panel.addMouseListener(new MouseAdapter()
				{
					@Override
					public void mouseClicked(MouseEvent e)
					{
						select(card);
					}
				});
				add(panel);
			}
		}
		if (!stillThere)
		{
			selectedCard = null;
		}
		revalidate();
		repaint();
		notifyListener();
	}

	/**
	 * Selects a card and highlights it
	 * @param card the card to select
	 */
	private void select(Card card)
	{
		selectedCard = card;
		for (java.awt.Component c : getComponents())
		{
			if (c instanceof CardPanel)
			{
				CardPanel panel = (CardPanel) c;
				panel.setSelected(panel.getCard() == card);
			}
		}
		notifyListener();
	}

	private void notifyListener()
	{
		if (selectionListener != null)
		{
			selectionListener.run();
		}
	}

	/**
	 * Sets what happens when the selected card changes
	 * @param listener the code to run
	 */
	public void setSelectionListener(Runnable listener)
	{
		this.selectionListener = listener;
	}

	/**
	 * @return the selected card, or null if none is selected
	 */
	public Card getSelectedCard()
	{
		return selectedCard;
	}
}
