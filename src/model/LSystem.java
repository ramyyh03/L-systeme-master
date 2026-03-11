package model;

import java.util.HashMap;
import java.util.Map;

public class LSystem {
    private String axiom;
    private Map<Character, String> rules;
    private int iterations;
    private int angle;
    private int length;
    private String result;

    public LSystem() {
        this.rules = new HashMap<>();
        this.result = "";
    }

    public LSystem(String axiom, Map<Character, String> rules, int iterations, int angle, int length) {
        this.axiom = axiom;
        this.rules = rules;
        this.iterations = iterations;
        this.angle = angle;
        this.length = length;
    }

    public String getAxiom () {
        return this.axiom;
    }
    public int getIterations() {
        return this.iterations;
    }
    public int getAngle() {
        return this.angle;
    }
    public Map<Character, String> getRules() {
        return this.rules;
    }
    public String getResult() {
        return result;
    }
    public int getLength() {
        return length;
    }

    public void setAxiom(String axiom) {
        this.axiom = axiom;
    }
    public void setIterations(int iterations) {
        this.iterations = iterations>10 ? 10 : iterations;
    }
    public void setAngle(int angle) {
        this.angle = angle;
    }
    public void setRules(Map<Character, String> rules) {
        this.rules = rules;
    }
    public void setResult(String result) {
        this.result = result;
    }
    public void setLength(int length) {
        this.length = length> 10 ? 10 : length;
    }
}

