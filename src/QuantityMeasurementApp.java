public class QuantityMeasurementApp {

    // UC1 + UC2: Compare two quantities (same or different units)
    public boolean compare(Quantity q1, Quantity q2) {
        if (q1 == null || q2 == null) {
            throw new IllegalArgumentException("Quantities cannot be null");
        }
        return Double.compare(q1.toBase(), q2.toBase()) == 0;
    }

    // UC3: Convert quantity to target unit
    public double convert(Quantity q, Unit targetUnit) {
        if (q == null || targetUnit == null) {
            throw new IllegalArgumentException("Invalid input");
        }
        double baseValue = q.toBase(); // convert to inches
        return baseValue / targetUnit.toBase(1);
    }

    // Optional main method (for quick run)
    public static void main(String[] args) {
        QuantityMeasurementApp app = new QuantityMeasurementApp();

        Quantity q1 = new Quantity(1, Unit.FEET);
        Quantity q2 = new Quantity(12, Unit.INCH);

        System.out.println("Are equal: " + app.compare(q1, q2));

        double result = app.convert(new Quantity(2, Unit.FEET), Unit.INCH);
        System.out.println("2 feet in inches: " + result);
    }
}


