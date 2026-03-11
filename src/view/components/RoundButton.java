package view.components;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.RoundRectangle2D;

import javax.swing.JButton;

public class RoundButton extends JButton {
	private Color backgroundColor = Color.white;
	private Color foregroundColor = Color.darkGray;
	private int largeurArc = 20;
	private int hauteurArc = 20;

	public RoundButton(String text) {
		super(text);
		setOpaque(false);
		setContentAreaFilled(false);
		setBorderPainted(false);
		setPreferredSize(new Dimension(250, 25));
		setFont(new Font("Tahoma", 1, 16));
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		Shape shape = new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), largeurArc, hauteurArc);
		g2.setColor(backgroundColor);
		g2.fill(shape);
		
		super.paintComponent(g2);
	}
	
	@Override
	protected void paintBorder(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		Shape shape = new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, largeurArc, hauteurArc);
		g2.setColor(foregroundColor);
		g2.draw(shape);
	}
}