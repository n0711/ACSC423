package com.n0711.acsc423.lab7;

final class Coordinates {
    private Coordinates() {}

    static double parse(String value, double limit) {
        double number;
        try {
            number = Double.parseDouble(value.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Enter a valid number.");
        }
        if (!Double.isFinite(number) || number < -limit || number > limit) {
            throw new IllegalArgumentException("Enter a number from -" + limit + " to " + limit + ".");
        }
        return number;
    }
}
