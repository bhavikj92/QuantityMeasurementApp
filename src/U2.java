public class U2 {

    static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Inches other = (Inches) obj;
            return Double.compare(this.value, other.value) == 0;
        }
    }

    public static void checkFeet(double a, double b) {
        Feet f1 = new Feet(a);
        Feet f2 = new Feet(b);

        System.out.println("Input: " + a + " ft and " + b + " ft");
        System.out.println("Output: Equal (" + f1.equals(f2) + ")");
    }

    public static void checkInches(double a, double b) {
        Inches i1 = new Inches(a);
        Inches i2 = new Inches(b);

        System.out.println("Input: " + a + " inch and " + b + " inch");
        System.out.println("Output: Equal (" + i1.equals(i2) + ")");
    }

    public static void main(String[] args) {

        checkInches(1.0, 1.0);
        checkFeet(1.0, 1.0);
    }
}