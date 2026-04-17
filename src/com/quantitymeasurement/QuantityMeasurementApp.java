package com.quantitymeasurement;

import java.util.Objects;

public class QuantityMeasurementApp {

    /**
     * Inner class representing a Feet measurement.
     * Implements value-based equality.
     */
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            // 1. Reflexive: Check if the object is compared with itself
            if (this == obj) return true;

            // 2. Null handling & Type Safety: Check if obj is null or not the same class
            if (obj == null || getClass() != obj.getClass()) return false;

            // 3. Casting and Value Comparison
            Feet other = (Feet) obj;

            // Using Double.compare() for floating-point precision safety
            return Double.compare(this.value, other.value) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value);
        }
    }
}