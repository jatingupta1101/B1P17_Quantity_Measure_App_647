@Test
public void given1YardAnd3Feet_WhenCompared_ShouldReturnTrue() {
    Quantity yard = new Quantity(1.0, LengthUnit.YARDS);
    Quantity feet = new Quantity(3.0, LengthUnit.FEET);
    Assert.assertEquals(yard, feet);
}

@Test
public void given1YardAnd36Inches_WhenCompared_ShouldReturnTrue() {
    Quantity yard = new Quantity(1.0, LengthUnit.YARDS);
    Quantity inches = new Quantity(36.0, LengthUnit.INCH);
    Assert.assertEquals(yard, inches);
}

@Test
public void given1CmAndPoint39Inches_WhenCompared_ShouldReturnTrue() {
    Quantity cm = new Quantity(1.0, LengthUnit.CENTIMETERS);
    Quantity inch = new Quantity(0.393701, LengthUnit.INCH);
    Assert.assertEquals(cm, inch);
}

@Test // Transitive Property Test
public void given1Yard3FeetAnd36Inches_AllShouldBeEqual() {
    Quantity yard = new Quantity(1.0, LengthUnit.YARDS);
    Quantity feet = new Quantity(3.0, LengthUnit.FEET);
    Quantity inch = new Quantity(36.0, LengthUnit.INCH);

    Assert.assertEquals(yard, feet);
    Assert.assertEquals(feet, inch);
    Assert.assertEquals(yard, inch);
}