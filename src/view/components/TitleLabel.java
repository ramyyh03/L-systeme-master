package view.components;

import javax.swing.JLabel;

import java.awt.Dimension;
import java.awt.Font;

public class TitleLabel extends JLabel {
    public TitleLabel(String title) {
		super(title);
        setPreferredSize(new Dimension(560, 25));
		setFont(new Font("Boulder", 2, 20));
	}
}
