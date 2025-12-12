package CalculatorApp;

public class Calculation {
	
	public double add(double x, double y) {
        return x + y;
    }

    public double subtract(double x, double y) {
        return x - y;
    }

    public double multiply(double x, double y) {
        return x * y;
    }

    public double divide(double x, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return x / b;
    }

    public double squareRoot(double x) {
        if (x < 0) {
            throw new ArithmeticException("Cannot calculate square root of negative number!");
        }
        return Math.sqrt(x);
    }

    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
}
