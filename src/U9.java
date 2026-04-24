enum WeightUnit {
    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double factor;

    WeightUnit(double factor) {
        this.factor = factor;
    }

    public double convertToBaseUnit(double value) {
        return value * factor;   // to kilogram
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factor;
    }
}

public class U9 {

    static class QuantityWeight {
        private final double value;
        private final WeightUnit unit;

        public QuantityWeight(double value, WeightUnit unit) {
            if (unit == null || Double.isNaN(value) || Double.isInfinite(value)) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }

        public QuantityWeight convertTo(WeightUnit targetUnit) {
            double kg = unit.convertToBaseUnit(value);
            double converted = targetUnit.convertFromBaseUnit(kg);
            return new QuantityWeight(converted, targetUnit);
        }

        public QuantityWeight add(QuantityWeight other) {
            return add(other, this.unit);
        }

        public QuantityWeight add(QuantityWeight other, WeightUnit targetUnit) {
            double kg1 = unit.convertToBaseUnit(value);
            double kg2 = other.unit.convertToBaseUnit(other.value);

            double sum = kg1 + kg2;
            double result = targetUnit.convertFromBaseUnit(sum);

            return new QuantityWeight(result, targetUnit);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof QuantityWeight)) return false;

            QuantityWeight other = (QuantityWeight) obj;

            double a = unit.convertToBaseUnit(value);
            double b = other.unit.convertToBaseUnit(other.value);

            return Math.abs(a - b) < 0.0001;
        }

        @Override
        public String toString() {
            return String.format("Quantity(%.3f, %s)", value, unit);
        }
    }

    public static void main(String[] args) {

        QuantityWeight w1 =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        QuantityWeight w2 =
                new QuantityWeight(1000.0, WeightUnit.GRAM);

        System.out.println("Equality: " + w1.equals(w2));

        System.out.println("Convert KG to Pound: " +
                w1.convertTo(WeightUnit.POUND));

        System.out.println("Add Default Unit: " +
                w1.add(w2));

        System.out.println("Add in Gram: " +
                w1.add(w2, WeightUnit.GRAM));
    }
}