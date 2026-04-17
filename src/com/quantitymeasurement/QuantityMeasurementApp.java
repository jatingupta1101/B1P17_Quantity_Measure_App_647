// --- UC2: Inches Equality Tests ---

@Test
public void givenTwoInchesObjectsWithSameValue_WhenCompared_ShouldReturnTrue() {
    QuantityMeasurementApp.Inches inch1 = new QuantityMeasurementApp.Inches(1.0);
    QuantityMeasurementApp.Inches inch2 = new QuantityMeasurementApp.Inches(1.0);
    Assert.assertEquals(inch1, inch2);
}

@Test
public void givenTwoInchesObjectsWithDifferentValue_WhenCompared_ShouldReturnFalse() {
    QuantityMeasurementApp.Inches inch1 = new QuantityMeasurementApp.Inches(1.0);
    QuantityMeasurementApp.Inches inch2 = new QuantityMeasurementApp.Inches(2.0);
    Assert.assertNotEquals(inch1, inch2);
}

@Test
public void givenAnInchesObject_WhenComparedWithNull_ShouldReturnFalse() {
    QuantityMeasurementApp.Inches inch = new QuantityMeasurementApp.Inches(1.0);
    Assert.assertNotEquals(null, inch);
}

@Test
public void givenAnInchesObject_WhenComparedWithFeet_ShouldReturnFalse() {
    QuantityMeasurementApp.Inches inch = new QuantityMeasurementApp.Inches(1.0);
    QuantityMeasurementApp.Feet feet = new QuantityMeasurementApp.Feet(1.0);
    // Tests Type Safety: Even if values are same, classes are different
    Assert.assertNotEquals(inch, feet);
}