package view.components;

import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JButton;


public class Button extends JButton {
    
    public Button(String text, int width) {
        super(text);
        setPreferredSize(new Dimension(width, 25));
		setFont(new Font("Boulder", 1, 15));
    }
}
