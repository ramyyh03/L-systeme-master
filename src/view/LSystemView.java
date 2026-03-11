package view;

import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.Dimension;

import java.util.Map;

import javax.swing.*;

import model.LSystem;
import view.components.Button;
import view.components.Graphic2D;
import view.components.Graphic3D;
import view.components.TextField;
import view.components.TextLabel;
import view.components.TitleLabel;

public class LSystemView extends JFrame {

    LSystem lSystem;
    TitleLabel lActions, lAxiom, lRules, lIterations, lAngle, lLength;
    TextLabel lAction, lRule;
    TextField fRuleSymbol, fRuleString, fAxiom, fIterations, fAngle, fLength;
    Button bAddRule, bSubmit, bReset;
    Graphic2D graphic2D;
    Graphic3D graphic3D;
    JPanel panel;

    public LSystemView (LSystem lSystem, String title) {
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        this.setSize(600, 900);
		this.setLocationRelativeTo(this);
        this.setTitle(title);
        
        this.lSystem = lSystem;
        
		this.initialization();
        
        this.setVisible(true);
    }

    public void initialization () {
        lActions = new TitleLabel("Actions:");
        lAxiom = new TitleLabel("Axiom:");
        lRules = new TitleLabel("Rules:");
        lIterations = new TitleLabel("Iterations:");
        lAngle = new TitleLabel("Angle");
        lLength = new TitleLabel("Length");
        
        lAction = new TextLabel();
        lRule = new TextLabel();

        fRuleSymbol = new TextField(100);
        fRuleString = new TextField(260);
        fAxiom = new TextField();
        fIterations = new TextField();
        fAngle = new TextField();
        fLength = new TextField();

        bAddRule = new Button("Add Rule", 180);
        bSubmit = new Button("Submit", 275);
        bReset = new Button("Reset", 275);
        
        lAction.append("A, B, C, D: Draw a line \nM, N: Move \n+: Turn right \n-: Turn left \n[: Push position \n]: Pop position \nOthers: Control the evolution of the graph \n |: Separating the results of the probabilistic rule (only in stochastic)");
        lAction.setPreferredSize(new Dimension(560, 160));
        lAction.setVisible(true);

        this.add(lActions);
        this.add(lAction);
        this.add(lAxiom);
        this.add(fAxiom);
        this.add(lRules);
        this.add(fRuleSymbol);
        this.add(fRuleString);
        this.add(bAddRule);
        this.add(lRule);
        this.add(lIterations);
        this.add(fIterations);
        this.add(lAngle);
        this.add(fAngle);
        this.add(lLength);
        this.add(fLength);
        this.add(bSubmit);
        this.add(bReset);
    }

    public void displayOnConsole(String result) {
        System.out.println(result);
    }

    public void displayRules(Map<Character, String> rules) {
        fRuleSymbol.setText("");
        fRuleString.setText("");
        lRule.setText("");
        int i = 0;
        for (Character symbol : rules.keySet()) {
            i ++;
            lRule.append(i + "-   " + symbol + " -> " + rules.get(symbol) + "\n");
        }
        lRule.setPreferredSize(new Dimension(560, 20*i));
        lRule.setVisible(true);
    }

    public String getRuleSymbol() {
        return fRuleSymbol.getText();
    }
    public String getRuleString() {
        return fRuleString.getText();
    }
    public String getAxiom() {
        return fAxiom.getText();
    }
    public String getIterations() {
        return fIterations.getText();
    }
    public String getAngle() {
        return fAngle.getText();
    }
    public String getLength() {
        return fLength.getText();
    }
    
    public void reset() {
        lRule.setVisible(false);
        fRuleSymbol.setText("");
        fRuleString.setText("");
        fAxiom.setText("");
        fIterations.setText("");
        fAngle.setText("");
        fLength.setText("");
    }

    public void draw2D() {
        graphic2D = new Graphic2D(lSystem);
        graphic2D.setVisible(true);
    }

    public void draw3D() {
        SwingUtilities.invokeLater(() -> {
            graphic3D = new Graphic3D(lSystem);
            graphic3D.setVisible(true);
        });
    }

    public void addRuleButtonListener(ActionListener listener) {
        bAddRule.addActionListener(listener);
    }
    public void submitButtonListener(ActionListener listener) {
        bSubmit.addActionListener(listener);
    }
    public void resetButtonListener(ActionListener listener) {
        bReset.addActionListener(listener);
    }
}

