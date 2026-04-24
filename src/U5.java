public class U5 {

    enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.393701 / 12.0);

        private final double factor;

        LengthUnit(double factor) {
            this.factor = factor;
        }

        public double getFactor() {
            return factor;
        }
    }

    static class Quantity {

        public static double convert(double value, LengthUnit source, LengthUnit target) {

            if (!Double.isFinite(value))
                throw new IllegalArgumentException("Invalid value");

            if (source == null || target == null)
                throw new IllegalArgumentException("Unit cannot be null");

            double baseFeet = value * source.getFactor();

            return baseFeet / target.getFactor();
        }
    }

    public static void main(String[] args) {

        System.out.println("Input: convert(1.0, FEET, INCHES) → Output: "
                + Quantity.convert(1.0, LengthUnit.FEET, LengthUnit.INCHES));

        System.out.println("Input: convert(3.0, YARDS, FEET) → Output: "
                + Quantity.convert(3.0, LengthUnit.YARDS, LengthUnit.FEET));

        System.out.println("Input: convert(36.0, INCHES, YARDS) → Output: "
                + Quantity.convert(36.0, LengthUnit.INCHES, LengthUnit.YARDS));

        System.out.println("Input: convert(1.0, CENTIMETERS, INCHES) → Output: "
                + Quantity.convert(1.0, LengthUnit.CENTIMETERS, LengthUnit.INCHES));

        System.out.println("Input: convert(0.0, FEET, INCHES) → Output: "
                + Quantity.convert(0.0, LengthUnit.FEET, LengthUnit.INCHES));
    }
}