import model.ContextualLSystem;
import model.LSystem;
import model.StochasticLSystem;
import view.LSystemView;
import view.components.RoundButton;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;

import controller.ContextualLSystemController;
import controller.LSystemController;
import controller.StochasticLSystemController;

public class App extends JFrame implements ActionListener {
    RoundButton bSimple, bContextual, bStochastic;

    public App () {
		setTitle("L-System Lindenmeyer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
		BufferedImage imageFond = null;
		try {
			imageFond = ImageIO.read(getClass().getResource("/img/tree.jpeg"));
		} catch (IOException e) {
			e.printStackTrace();
		}

        JLabel image = new JLabel(new ImageIcon(imageFond));
		image.setBounds(0, 0, imageFond.getWidth(), imageFond.getHeight());

        bSimple = new RoundButton("Simple L System");
        bSimple.addActionListener(this);
		bSimple.setBounds(530, 340, 230, 40);
        
        bContextual = new RoundButton("Contextual L System");
        bContextual.addActionListener(this);
		bContextual.setBounds(530, 400, 230, 40);

        bStochastic = new RoundButton("Stochastic L System");
        bStochastic.addActionListener(this);
		bStochastic.setBounds(530, 460, 230, 40);

        JLayeredPane layeredPane = new JLayeredPane();
		layeredPane.setPreferredSize(new Dimension(imageFond.getWidth(), imageFond.getHeight()));

		layeredPane.add(image, -1);
		layeredPane.add(bSimple, 0);
		layeredPane.add(bContextual, 0);
		layeredPane.add(bStochastic, 0);

        getContentPane().add(layeredPane, BorderLayout.CENTER);
        pack();
		setLocationRelativeTo(this);
        setVisible(true);
    }
    @Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == bSimple) {
            LSystem lSystem = new LSystem();
            LSystemView lSystemView = new LSystemView(lSystem, "Simple L-System");
            new LSystemController(lSystem, lSystemView);
        } else if (e.getSource() == bStochastic) {
            StochasticLSystem lSystem = new StochasticLSystem();
            LSystemView lSystemView = new LSystemView(lSystem, "Stochastic L-System");
            new StochasticLSystemController(lSystem, lSystemView);
         } else if (e.getSource() == bContextual) {
            ContextualLSystem lSystem = new ContextualLSystem();
            LSystemView lSystemView = new LSystemView(lSystem, "Contextual L-System");
            new ContextualLSystemController(lSystem, lSystemView);
        }
	}
    public static void main(String[] args) {
        new App();
    }
}
