
package com.example;

public class calc {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        calc c = new calc();

        System.out.println("Addition: " + c.add(20, 10));
        System.out.println("Subtraction: " + c.subtract(20, 10));
        System.out.println("Multiplication: " + c.multiply(20, 10));
        System.out.println("Division: " + c.divide(20, 10));
    }
}
