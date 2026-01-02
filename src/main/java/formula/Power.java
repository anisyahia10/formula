package formula;

public class Power implements Formula {
    private Formula base;
    private double exponent;

    public Power(Formula base, double exponent) {
        this.base = base;
        this.exponent = exponent;
    }

    @Override
    public String asString() {
        return base.asString() + "^" + exponent;
    }

    @Override
    public Double asValue() {
        return Math.pow(base.asValue(), exponent);
    }

    @Override
    public String symbol() {
        return "";
    }
}
