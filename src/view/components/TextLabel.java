package view.components;

import javax.swing.JTextArea;

import java.awt.Font;

public class TextLabel extends JTextArea {
    public TextLabel() {
        setEditable(false);
        setAutoscrolls(true);
        setVisible(false);
		setFont(new Font("Boulder", 1, 15));
	}
}
