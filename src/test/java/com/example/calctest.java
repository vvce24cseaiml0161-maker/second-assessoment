
package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class calctest {

    calc c = new calc();

    @Test
    public void testAddition() {
        Assert.assertEquals(c.add(20, 10), 30);
    }

    @Test
    public void testSubtraction() {
        Assert.assertEquals(c.subtract(20, 10), 10);
    }

    @Test
    public void testMultiplication() {
        Assert.assertEquals(c.multiply(20, 10), 200);
    }

    @Test
    public void testDivision() {
        Assert.assertEquals(c.divide(20, 10), 2.0);
    }

    @Test
    public void testDivisionByZero() {
        Assert.expectThrows(
            ArithmeticException.class,
            () -> c.divide(20, 0)
        );
    }
}
