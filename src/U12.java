// U12.java
// Quantity Measurement Application - UC12

interface IMeasurable {
    double getConversionFactor();
    double convertToBaseUnit(double value);
    double convertFromBaseUnit(double baseValue);
    String getUnitName();
}

// ---------------- LENGTH ----------------
enum LengthUnit implements IMeasurable {
    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(1.0 / 30.48);

    private final double factor;

    LengthUnit(double factor) {
        this.factor = factor;
    }

    public double getConversionFactor() {
        return factor;
    }

    public double convertToBaseUnit(double value) {
        return value * factor;
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factor;
    }

    public String getUnitName() {
        return name();
    }
}

// ---------------- WEIGHT ----------------
enum WeightUnit implements IMeasurable {
    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double factor;

    WeightUnit(double factor) {
        this.factor = factor;
    }

    public double getConversionFactor() {
        return factor;
    }

    public double convertToBaseUnit(double value) {
        return value * factor;
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factor;
    }

    public String getUnitName() {
        return name();
    }
}

// ---------------- VOLUME ----------------
enum VolumeUnit implements IMeasurable {
    LITRE(1.0),
    MILLILITRE(0.001),
    GALLON(3.78541);

    private final double factor;

    VolumeUnit(double factor) {
        this.factor = factor;
    }

    public double getConversionFactor() {
        return factor;
    }

    public double convertToBaseUnit(double value) {
        return value * factor;
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factor;
    }

    public String getUnitName() {
        return name();
    }
}

// ---------------- GENERIC QUANTITY ----------------
class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        if (unit == null || Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Invalid Quantity");
        }

        this.value = value;
        this.unit = unit;
    }

    public Quantity<U> add(Quantity<U> other) {
        return add(other, unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        validate(other, targetUnit);

        double result =
                unit.convertToBaseUnit(value) +
                        other.unit.convertToBaseUnit(other.value);

        return new Quantity<>(
                round(targetUnit.convertFromBaseUnit(result)),
                targetUnit
        );
    }

    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, unit);
    }

    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        validate(other, targetUnit);

        double result =
                unit.convertToBaseUnit(value) -
                        other.unit.convertToBaseUnit(other.value);

        return new Quantity<>(
                round(targetUnit.convertFromBaseUnit(result)),
                targetUnit
        );
    }

    public double divide(Quantity<U> other) {
        validate(other, unit);

        double divisor =
                other.unit.convertToBaseUnit(other.value);

        if (divisor == 0) {
            throw new ArithmeticException("Division by zero");
        }

        return round(
                unit.convertToBaseUnit(value) / divisor
        );
    }

    public Quantity<U> convertTo(U targetUnit) {
        double base =
                unit.convertToBaseUnit(value);

        return new Quantity<>(
                round(targetUnit.convertFromBaseUnit(base)),
                targetUnit
        );
    }

    private void validate(Quantity<U> other, U targetUnit) {

        if (other == null || targetUnit == null) {
            throw new IllegalArgumentException("Null argument");
        }

        if (unit.getClass() != other.unit.getClass()) {
            throw new IllegalArgumentException(
                    "Cross category operation"
            );
        }
    }

    private double round(double val) {
        return Math.round(val * 100.0) / 100.0;
    }

    public String toString() {
        return "Quantity(" + value + ", "
                + unit.getUnitName() + ")";
    }
}

// ---------------- MAIN CLASS ----------------
public class U12 {

    public static void main(String[] args) {

        Quantity<LengthUnit> l1 =
                new Quantity<>(10, LengthUnit.FEET);

        Quantity<LengthUnit> l2 =
                new Quantity<>(6, LengthUnit.INCHES);

        System.out.println("Length:");
        System.out.println(l1.subtract(l2));
        System.out.println(l1.subtract(l2,
                LengthUnit.INCHES));
        System.out.println(l1.divide(
                new Quantity<>(2, LengthUnit.FEET)));

        Quantity<WeightUnit> w1 =
                new Quantity<>(10,
                        WeightUnit.KILOGRAM);

        Quantity<WeightUnit> w2 =
                new Quantity<>(5000,
                        WeightUnit.GRAM);

        System.out.println("\nWeight:");
        System.out.println(w1.subtract(w2));
        System.out.println(w1.divide(w2));

        Quantity<VolumeUnit> v1 =
                new Quantity<>(5,
                        VolumeUnit.LITRE);

        Quantity<VolumeUnit> v2 =
                new Quantity<>(500,
                        VolumeUnit.MILLILITRE);

        System.out.println("\nVolume:");
        System.out.println(v1.subtract(v2));
        System.out.println(v1.divide(v2));
    }
}