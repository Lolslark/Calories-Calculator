package org.example;

public class Converter {

    public static double stepToDistance (int steps) {
        return (steps * 0.75) / 1000;
    }

    public static int stepToCalories (int steps) {
        return steps/20;
    }
}
