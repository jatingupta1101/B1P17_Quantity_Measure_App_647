package com.quantitymeasurement;

import org.junit.Assert;
import org.junit.Test;
import com.quantitymeasurement.QuantityMeasurementApp.Quantity;
import com.quantitymeasurement.QuantityMeasurementApp.LengthUnit;

public class QuantityMeasurementAppTest {

    @Test
    public void given1FeetAnd1Feet_WhenCompared_ShouldReturnTrue() {
        Quantity feet1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity feet2 = new Quantity(1.0, LengthUnit.FEET);
        Assert.assertEquals(feet1, feet2);
    }

    @Test
    public void given1InchAnd1Inch_WhenCompared_ShouldReturnTrue() {
        Quantity inch1 = new Quantity(1.0, LengthUnit.INCH);
        Quantity inch2 = new Quantity(1.0, LengthUnit.INCH);
        Assert.assertEquals(inch1, inch2);
    }

    @Test // UC3 Key Feature: Cross-Unit Equality
    public void given1FeetAnd12Inches_WhenCompared_ShouldReturnTrue() {
        Quantity feet = new Quantity(1.0, LengthUnit.FEET);
        Quantity inches = new Quantity(12.0, LengthUnit.INCH);
        Assert.assertEquals(feet, inches);
    }

    @Test
    public void given12InchesAnd1Feet_WhenCompared_ShouldReturnTrue() {
        Quantity inches = new Quantity(12.0, LengthUnit.INCH);
        Quantity feet = new Quantity(1.0, LengthUnit.FEET);
        Assert.assertEquals(inches, feet);
    }

    @Test
    public void given1FeetAnd2Feet_WhenCompared_ShouldReturnFalse() {
        Quantity feet1 = new Quantity(1.0, LengthUnit.FEET);
        Quantity feet2 = new Quantity(2.0, LengthUnit.FEET);
        Assert.assertNotEquals(feet1, feet2);
    }

    @Test
    public void givenQuantity_WhenComparedWithNull_ShouldReturnFalse() {
        Quantity feet = new Quantity(1.0, LengthUnit.FEET);
        Assert.assertNotEquals(null, feet);
    }
}