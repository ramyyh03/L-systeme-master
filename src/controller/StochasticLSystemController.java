package controller;

import java.util.regex.Pattern;

import model.StochasticLSystem;
import view.LSystemView;

public class StochasticLSystemController extends LSystemController {
    private StochasticLSystem lSystem;

    public StochasticLSystemController(StochasticLSystem lSystem, LSystemView view) {
        super(lSystem, view);
        this.lSystem = lSystem;
    }

    @Override
    public void execute() {
        String step = lSystem.getAxiom();
        String result = "";
        
        for (int i = 0; i < lSystem.getIterations(); i++) {
            result = "";
            for (int j = 0; j < step.length(); j++) {
                Character symbol = step.charAt(j);
                result += lSystem.getRules().containsKey(symbol) ? getResult(symbol) : symbol.toString();
            }
            step = result;
        }

        lSystem.setResult(result);
    }

    private String getResult(Character symbol) {
        float random = lSystem.getRandom().nextFloat();
        String[] results = lSystem.getRules().get(symbol).split(Pattern.quote("|"));

        int i = Math.round(random*(results.length-1));
        return results[i];
    }
}
