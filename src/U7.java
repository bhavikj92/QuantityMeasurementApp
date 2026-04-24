public class U7 {

    enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084);

        private final double factor;

        LengthUnit(double factor) {
            this.factor = factor;
        }

        public double getFactor() {
            return factor;
        }
    }

    static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        public QuantityLength add(QuantityLength other, LengthUnit targetUnit) {
            double base1 = this.value * this.unit.getFactor();
            double base2 = other.value * other.unit.getFactor();

            double sumInFeet = base1 + base2;
            double result = sumInFeet / targetUnit.getFactor();

            return new QuantityLength(result, targetUnit);
        }

        @Override
        public String toString() {
            return String.format("Quantity(%.3f, %s)", value, unit);
        }
    }

    public static void main(String[] args) {

        QuantityLength q1 =
                new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 =
                new QuantityLength(12.0, LengthUnit.INCHES);

        System.out.println("Feet Result   : " +
                q1.add(q2, LengthUnit.FEET));

        System.out.println("Inches Result : " +
                q1.add(q2, LengthUnit.INCHES));

        System.out.println("Yards Result  : " +
                q1.add(q2, LengthUnit.YARDS));

        System.out.println("CM Result     : " +
                q1.add(q2, LengthUnit.CENTIMETERS));
    }
}