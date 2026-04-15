public class Quantity {

    private double value;
    private Unit unit;

    public Quantity(double value, Unit unit) {
        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public Unit getUnit() {
        return unit;
    }

    // Convert this quantity to base unit (inches)
    public double toBase() {
        return unit.toBase(value);
    }
}