package model;

import java.util.Random;

public class StochasticLSystem extends LSystem {
    private Random random;

    public StochasticLSystem() {
        super();
        this.random = new Random();
    }

    public Random getRandom() {
        return random;
    }
}
