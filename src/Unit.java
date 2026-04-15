public enum Unit {
    FEET(12),
    INCH(1);

    private final double factor;

    Unit(double factor) {
        this.factor = factor;
    }

    // Convert given value to base unit (inches)
    public double toBase(double value) {
        return value * factor;
    }
}