package view.components;

import java.awt.Graphics;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;

import model.LSystem;

public class Graphic2D extends JFrame {
    Graph graph;
    
    public Graphic2D (LSystem lSystem) {
        this.setTitle("L-System 2D Graph");
        this.setSize(800, 600);
		this.setLocationRelativeTo(this);

        graph = new Graph(lSystem);
        this.add(graph);
    }

    private static class Graph extends JPanel {
        LSystem lSystem;
        public Graph(LSystem lSystem) {
            this.lSystem = lSystem;
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            int X, Y;
            String result = lSystem.getResult();
            int angle = lSystem.getAngle();
            int length = lSystem.getLength();

            System.out.println(result);
    
            ArrayList<Integer> xs = new ArrayList<>();
            ArrayList<Integer> ys = new ArrayList<>();
            ArrayList<Integer> ds = new ArrayList<>();
            xs.add(400);
            ys.add(300);
            ds.add(90);
    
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
