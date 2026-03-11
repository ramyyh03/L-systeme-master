package controller;

import view.LSystemView;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import model.LSystem;

public class LSystemController {
    private LSystem lSystem;
    private LSystemView view;

    public LSystemController(LSystem lSystem, LSystemView view) {
        this.lSystem = lSystem;
        this.view = view;

        view.addRuleButtonListener(new AddRuleButtonListener());
        view.submitButtonListener(new SubmitButtonListener());
        view.resetButtonListener(new ResetButtonListener());
    }

    public void execute() {
        String step = lSystem.getAxiom();
        String result = "";
        
        for (int i = 0; i < lSystem.getIterations(); i++) {
            result = "";
            for (int j = 0; j < step.length(); j++) {
                Character symbol = step.charAt(j);
                // if exist rule to apply ? add successor of rule to result : else add symbol to result
                result += lSystem.getRules().containsKey(symbol) ? lSystem.getRules().get(symbol) : symbol.toString();
            }
            step = result;
        }

        lSystem.setResult(result);
    }

    public void update(String axiom, int iterations, int angle, int length) {
        lSystem.setAxiom(axiom);
        lSystem.setIterations(iterations);
        lSystem.setAngle(angle);
        lSystem.setLength(length);
        execute();
    }

    private class AddRuleButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Character c = view.getRuleSymbol().charAt(0);
            String s = view.getRuleString();
            
            lSystem.getRules().put(c, s);
            
            view.displayRules(lSystem.getRules());;
        }
    }

    private class SubmitButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String axiom = view.getAxiom();
            int iterations = Integer.parseInt(view.getIterations());
            int angle = Integer.parseInt(view.getAngle());
            int length = Integer.parseInt(view.getLength());
            
            update(axiom, iterations, angle, length);

            view.draw2D();
            view.draw3D();
        }
    }

    private class ResetButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            lSystem.getRules().clear();
            update("", 0, 0, 0);
            view.reset();
        }
    }
}

