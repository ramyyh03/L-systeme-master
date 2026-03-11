package view.components;

import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JTextField;

public class TextField extends JTextField {

    public TextField() {
        super();
        setPreferredSize(new Dimension(560, 25));
		setFont(new Font("Boulder", 1, 15));
    }

    public TextField(int width) {
        super();
        setPreferredSize(new Dimension(width, 25));
		setFont(new Font("Boulder", 1, 15));
    }
}
