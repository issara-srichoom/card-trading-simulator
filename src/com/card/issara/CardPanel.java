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

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.JPanel;

/**
 * Purpose: The reponsibility of CardPanel is to draw one card, face up with its picture or
 * face down, with an optional count and selection border.
 *
 * CardPanel is-a JPanel
 */
public class CardPanel extends JPanel
{
	private Card card;
	private boolean faceUp;
	private boolean selected;
	private int count;
	private Image image;

	/**
	 * Creates an empty card panel
	 * @param width the panel's width in pixels
	 * @param height the panel's height in pixels
	 */
	public CardPanel(int width, int height)
	{
		setPreferredSize(new Dimension(width, height));
		setOpaque(false);
	}

	/**
	 * Shows a card. The picture loads in the background and appears when it is ready.
	 * @param card the card to show, or null to show nothing
	 * @param faceUp true to show the front of the card, false to show the back
	 */
	public void setCard(Card card, boolean faceUp)
	{
		this.card = card;
		this.faceUp = faceUp;
		this.image = card == null ? null : Toolkit.getDefaultToolkit().getImage(card.getImageURL());
		repaint();
	}

	/**
	 * Turns the card to show its front
	 */
	public void reveal()
	{
		faceUp = true;
		repaint();
	}

	/**
	 * @return true if the front of the card is showing
	 */
	public boolean isFaceUp()
	{
		return faceUp;
	}

	/**
	 * @return the card being shown, or null
	 */
	public Card getCard()
	{
		return card;
	}

	/**
	 * Sets the number shown in the corner when the player owns more than one copy
	 * @param count how many copies are owned
	 */
	public void setCount(int count)
	{
		this.count = count;
		repaint();
	}

	/**
	 * Shows or hides the border that marks the selected card
	 * @param selected true to show the border
	 */
	public void setSelected(boolean selected)
	{
		this.selected = selected;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		if (card == null)
		{
			return;
		}
		Graphics2D g2 = (Graphics2D) g.create();
		// keep the 5:7 shape of a card
		int h = Math.min(getHeight(), getWidth() * 7 / 5);
		int w = h * 5 / 7;
		int x = (getWidth() - w) / 2;
		int y = (getHeight() - h) / 2;
		if (faceUp)
		{
			g2.setColor(Color.WHITE);
			g2.fillRoundRect(x, y, w, h, 12, 12);
			g2.setColor(Color.DARK_GRAY);
			g2.drawRoundRect(x, y, w, h, 12, 12);
			g2.setFont(getFont().deriveFont(Font.BOLD, 12f));
			g2.drawString(card.getName(), x + 6, y + h / 2);
			g2.drawImage(image, x, y, w, h, this);
		}
		else
		{
			g2.setColor(new Color(20, 40, 110));
			g2.fillRoundRect(x, y, w, h, 12, 12);
			g2.setColor(Color.WHITE);
			g2.setFont(getFont().deriveFont(Font.BOLD, 16f));
			g2.drawString("CARD", x + w / 2 - 22, y + h / 2);
		}
		if (selected)
		{
			g2.setColor(new Color(255, 140, 0));
			g2.setStroke(new BasicStroke(4));
			g2.drawRoundRect(x, y, w, h, 12, 12);
		}
		if (faceUp && count > 1)
		{
			g2.setFont(getFont().deriveFont(Font.BOLD, 13f));
			FontMetrics fm = g2.getFontMetrics();
			String text = "x" + count;
			int badgeWidth = fm.stringWidth(text) + 12;
			int badgeHeight = fm.getHeight() + 2;
			int bx = x + w - badgeWidth - 4;
			int by = y + h - badgeHeight - 4;
			g2.setColor(new Color(0, 0, 0, 190));
			g2.fillRoundRect(bx, by, badgeWidth, badgeHeight, 10, 10);
			g2.setColor(Color.WHITE);
			g2.drawString(text, bx + 6, by + fm.getAscent() + 1);
		}
		g2.dispose();
	}
}
