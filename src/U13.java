// src/U13.java

import java.util.function.DoubleBinaryOperator;

interface IMeasurable {
    double getConversionFactor();
    double convertToBaseUnit(double value);
    double convertFromBaseUnit(double baseValue);
    String getUnitName();
}

// ---------- LENGTH ----------
enum LengthUnit implements IMeasurable {
    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(1.0 / 30.48);

    private final double factor;

    LengthUnit(double factor) {
        this.factor = factor;
    }

    public double getConversionFactor() { return factor; }
    public double convertToBaseUnit(double value) { return value * factor; }
    public double convertFromBaseUnit(double baseValue) { return baseValue / factor; }
    public String getUnitName() { return name(); }
}

// ---------- WEIGHT ----------
enum WeightUnit implements IMeasurable {
    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double factor;

    WeightUnit(double factor) {
        this.factor = factor;
    }

    public double getConversionFactor() { return factor; }
    public double convertToBaseUnit(double value) { return value * factor; }
    public double convertFromBaseUnit(double baseValue) { return baseValue / factor; }
    public String getUnitName() { return name(); }
}

// ---------- VOLUME ----------
enum VolumeUnit implements IMeasurable {
    LITRE(1.0),
    MILLILITRE(0.001),
    GALLON(3.78541);

    private final double factor;

    VolumeUnit(double factor) {
        this.factor = factor;
    }

    public double getConversionFactor() { return factor; }
    public double convertToBaseUnit(double value) { return value * factor; }
    public double convertFromBaseUnit(double baseValue) { return baseValue / factor; }
    public String getUnitName() { return name(); }
}

// ---------- QUANTITY ----------
class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        if (unit == null || Double.isNaN(value) || Double.isInfinite(value))
            throw new IllegalArgumentException("Invalid quantity");

        this.value = value;
        this.unit = unit;
    }

    private enum ArithmeticOperation {
        ADD((a, b) -> a + b),
        SUBTRACT((a, b) -> a - b),
        DIVIDE((a, b) -> {
            if (b == 0)
                throw new ArithmeticException("Division by zero");
            return a / b;
        });

        private final DoubleBinaryOperator operator;

        ArithmeticOperation(DoubleBinaryOperator operator) {
            this.operator = operator;
        }

        double compute(double a, double b) {
            return operator.applyAsDouble(a, b);
        }
    }

    private void validateArithmeticOperands(
            Quantity<U> other,
            U targetUnit,
            boolean targetRequired) {

        if (other == null)
            throw new IllegalArgumentException("Other quantity cannot be null");

        if (targetRequired && targetUnit == null)
            throw new IllegalArgumentException("Target unit cannot be null");

        if (unit.getClass() != other.unit.getClass())
            throw new IllegalArgumentException("Cross category operation");
    }

    private double performBaseArithmetic(
            Quantity<U> other,
            ArithmeticOperation operation) {

        double first = unit.convertToBaseUnit(value);
        double second = other.unit.convertToBaseUnit(other.value);

        return operation.compute(first, second);
    }

    public Quantity<U> add(Quantity<U> other) {
        return add(other, unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);

        double result =
                performBaseArithmetic(other, ArithmeticOperation.ADD);

        return new Quantity<>(
                round(targetUnit.convertFromBaseUnit(result)),
                targetUnit
        );
    }

    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, unit);
    }

    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);

        double result =
                performBaseArithmetic(other, ArithmeticOperation.SUBTRACT);

        return new Quantity<>(
                round(targetUnit.convertFromBaseUnit(result)),
                targetUnit
        );
    }

    public double divide(Quantity<U> other) {
        validateArithmeticOperands(other, null, false);

        return performBaseArithmetic(
                other,
                ArithmeticOperation.DIVIDE
        );
    }

    public Quantity<U> convertTo(U targetUnit) {
        double base = unit.convertToBaseUnit(value);

        return new Quantity<>(
                round(targetUnit.convertFromBaseUnit(base)),
                targetUnit
        );
    }

    private double round(double val) {
        return Math.round(val * 100.0) / 100.0;
    }

    public String toString() {
        return "Quantity(" + value + ", " + unit.getUnitName() + ")";
    }
}

// ---------- MAIN ----------
public class U13 {

    public static void main(String[] args) {

        Quantity<LengthUnit> l1 =
                new Quantity<>(10, LengthUnit.FEET);

        Quantity<LengthUnit> l2 =
                new Quantity<>(6, LengthUnit.INCHES);

        System.out.println(l1.add(l2));
        System.out.println(l1.subtract(l2));
        System.out.println(l1.divide(
                new Quantity<>(2, LengthUnit.FEET)));

        Quantity<WeightUnit> w1 =
                new Quantity<>(10, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> w2 =
                new Quantity<>(5000, WeightUnit.GRAM);

        System.out.println(w1.add(w2, WeightUnit.GRAM));
        System.out.println(w1.subtract(w2));
        System.out.println(w1.divide(w2));

        Quantity<VolumeUnit> v1 =
                new Quantity<>(5, VolumeUnit.LITRE);

        Quantity<VolumeUnit> v2 =
                new Quantity<>(2, VolumeUnit.LITRE);

        System.out.println(v1.subtract(v2, VolumeUnit.MILLILITRE));
        System.out.println(v1.divide(v2));
    }
}