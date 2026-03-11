package controller;

import model.ContextualLSystem;
import view.LSystemView;

public class ContextualLSystemController extends LSystemController {
    private ContextualLSystem lSystem;
    
    public ContextualLSystemController(ContextualLSystem lSystem, LSystemView view) {
        super(lSystem, view);
    }

    @Override
    public void execute() {
        String step = lSystem.getAxiom();
        String result = "";
        
        for (int i = 0; i < lSystem.getIterations(); i++) {
            result = "";
            for (int j = 0; j < step.length(); j++) {
                Character symbol = step.charAt(j);
                result += lSystem.getRules().containsKey(symbol) ? lSystem.getRules().get(symbol) : symbol.toString();
            }
            step = result;
        }

        lSystem.setResult(result);
    }
}
