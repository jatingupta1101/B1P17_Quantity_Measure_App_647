package com.quantitymeasurement;

import org.junit.Assert;
import org.junit.Test;

public class QuantityMeasurementAppTest {

    // testEquality_SameValue()
    @Test
    public void givenTwoFeetObjectsWithSameValue_WhenCompared_ShouldReturnTrue() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);
        Assert.assertEquals(feet1, feet2);
    }

    // testEquality_DifferentValue()
    @Test
    public void givenTwoFeetObjectsWithDifferentValue_WhenCompared_ShouldReturnFalse() {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(2.0);
        Assert.assertNotEquals(feet1, feet2);
    }

    // testEquality_SameReference()
    @Test
    public void givenAFootObject_WhenComparedWithSelf_ShouldReturnTrue() {
        Feet feet = new Feet(1.0);
        Assert.assertEquals(feet, feet);
    }

    // testEquality_NullComparison()
    @Test
    public void givenAFootObject_WhenComparedWithNull_ShouldReturnFalse() {
        Feet feet = new Feet(1.0);
        Assert.assertNotEquals(null, feet);
    }

    // testEquality_TypeSafety()
    @Test
    public void givenAFootObject_WhenComparedWithDifferentType_ShouldReturnFalse() {
        Feet feet = new Feet(1.0);
        Object otherType = new Object();
        Assert.assertNotEquals(feet, otherType);
    }
}