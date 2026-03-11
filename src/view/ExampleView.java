package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JFrame;
import javax.swing.JPanel;

import model.LSystem;
import view.components.Button;

public class ExampleView extends JFrame implements ActionListener {
    LSystem lSystem;
    Graph graph;
    Button bBinaryTree, bCantorSet, bKochCurve, bSierpinskiTriangle, bDragonCurve, bFractalPlant;

    public ExampleView (LSystem lSystem) {
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        this.setSize(600, 900);
		this.setLocationRelativeTo(this);
        this.setTitle("L-System Examples");
        this.lSystem = lSystem;
		this.initialization();
        
        this.setVisible(true);
    }

    private void initialization() {
        graph = new Graph(lSystem);
        this.add(graph);

        bBinaryTree = new Button("Binary Tree L-System", 560);
        bCantorSet = new Button("Cantor Set L-System", 560);
        bKochCurve = new Button("Koch Curve L-System", 560);
        bSierpinskiTriangle = new Button("Sierpinski Triangle L-System", 560);
        bDragonCurve = new Button("Dragon Curve L-System", 560);
        bFractalPlant = new Button("Fractal Plant L-System", 560);

        this.add(bBinaryTree);
        bBinaryTree.addActionListener(this);
        this.add(bCantorSet);
        this.add(bKochCurve);
        this.add(bSierpinskiTriangle);
        this.add(bDragonCurve);
        this.add(bFractalPlant);
    }

    @Override
	public void actionPerformed(ActionEvent e) {
        Map<Character, String> rules;
        String axiom;
        int angle;
        int iterations = 5;
        int length = 5;
		if (e.getSource() == bBinaryTree) {
            axiom = "A";
            angle = 45;
            rules = new HashMap<>();
            rules.put('A', "B[A]A");
            rules.put('B', "BB");
        } else {
            axiom = "A";
            angle = 90;
            rules = new HashMap<>();
            rules.put('A', "axiom");
        }
        lSystem.setIterations(iterations);
        lSystem.setLength(length);
        lSystem.setAxiom(axiom);
        lSystem.setAngle(angle);
        lSystem.setRules(rules);
	}

    private static class Graph extends JPanel {
        LSystem lSystem;
        public Graph(LSystem lSystem) {
            this.lSystem = lSystem;
            this.setPreferredSize(new Dimension(560, 560));
            this.setBackground(new Color(125));
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            int X, Y;
            String result = lSystem.getResult();
            int angle = lSystem.getAngle();
            int length = lSystem.getLength();
    
            ArrayList<Integer> xs = new ArrayList<>();
            ArrayList<Integer> ys = new ArrayList<>();
            ArrayList<Integer> ds = new ArrayList<>();
            xs.add(560);
            ys.add(280);
            ds.add(0);
    
            for (Character symbol : result.toCharArray()) {
                int i = xs.size()-1; // || ys.size()-1
                int x = xs.get(i);
                int y = ys.get(i);
                int d = ds.get(i);
                // Actions
                switch (symbol) {
                    case 'A':
                    case 'B':
                    case 'C':
                    case 'D':
                        // Draw line
                        X = x + (int) Math.round(length * Math.cos(Math.toRadians(d)));
                        Y = y - (int) Math.round(length * Math.sin(Math.toRadians(d)));
                        g.drawLine(x, y, X, Y);
                        xs.set(i, X);
                        ys.set(i, Y);
                        break;
                    case 'M':
                    case 'N':
                        // Move
                        X = x + (int) Math.round(length * Math.cos(Math.toRadians(d)));
                        Y = y - (int) Math.round(length * Math.sin(Math.toRadians(d)));
                        xs.set(i, X);
                        ys.set(i, Y);
                        break;
                    case '+':
                        // Turn right
                        ds.set(i, d + angle);
                        break;
                    case '-':
                        // Turn left
                        ds.set(i, d - angle);
                        break;
                    case '[':
                        // Push position and angle
                        xs.add(x);
                        ys.add(y);
                        ds.add(d);
                        break;
                    case ']':
                        // Pop position and angle
                        xs.remove(i);
                        ys.remove(i);
                        ds.remove(i);
                        break;
                }
            }
        }
    
    }
}
