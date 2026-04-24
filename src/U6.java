public class U6 {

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
        private final double value;
        private final LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        private double toFeet() {
            return value * unit.getFactor();
        }

        public Quantity add(Quantity other) {

            if (other == null)
                throw new IllegalArgumentException("Second quantity cannot be null");

            double totalFeet = this.toFeet() + other.toFeet();

            double resultValue = totalFeet / this.unit.getFactor();

            return new Quantity(resultValue, this.unit);
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }
    }

    public static void main(String[] args) {

        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(2.0, FEET))");
        System.out.println("Output: " +
                new Quantity(1.0, LengthUnit.FEET)
                        .add(new Quantity(2.0, LengthUnit.FEET)));

        System.out.println();

        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES))");
        System.out.println("Output: " +
                new Quantity(1.0, LengthUnit.FEET)
                        .add(new Quantity(12.0, LengthUnit.INCHES)));

        System.out.println();

        System.out.println("Input: add(Quantity(12.0, INCHES), Quantity(1.0, FEET))");
        System.out.println("Output: " +
                new Quantity(12.0, LengthUnit.INCHES)
                        .add(new Quantity(1.0, LengthUnit.FEET)));

        System.out.println();

        System.out.println("Input: add(Quantity(1.0, YARDS), Quantity(3.0, FEET))");
        System.out.println("Output: " +
                new Quantity(1.0, LengthUnit.YARDS)
                        .add(new Quantity(3.0, LengthUnit.FEET)));

        System.out.println();

        System.out.println("Input: add(Quantity(36.0, INCHES), Quantity(1.0, YARDS))");
        System.out.println("Output: " +
                new Quantity(36.0, LengthUnit.INCHES)
                        .add(new Quantity(1.0, LengthUnit.YARDS)));

        System.out.println();

        System.out.println("Input: add(Quantity(2.54, CENTIMETERS), Quantity(1.0, INCHES))");
        System.out.println("Output: " +
                new Quantity(2.54, LengthUnit.CENTIMETERS)
                        .add(new Quantity(1.0, LengthUnit.INCHES)));

        System.out.println();

        System.out.println("Input: add(Quantity(5.0, FEET), Quantity(0.0, INCHES))");
        System.out.println("Output: " +
                new Quantity(5.0, LengthUnit.FEET)
                        .add(new Quantity(0.0, LengthUnit.INCHES)));

        System.out.println();

        System.out.println("Input: add(Quantity(5.0, FEET), Quantity(-2.0, FEET))");
        System.out.println("Output: " +
                new Quantity(5.0, LengthUnit.FEET)
                        .add(new Quantity(-2.0, LengthUnit.FEET)));
    }
}