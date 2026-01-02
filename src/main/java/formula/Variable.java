package formula;

public class Variable implements Formula {
    private String v;
    private double d;
    public Variable(String variable, double i) {
        v = variable;
        d = i;
    }

    @Override
    public String asString() {
        return v+" = " + d;
    }

    @Override
    public Double asValue() {
        return d;
    }

    @Override
    public String symbol() {
        return "";
    }

    public void set(double d){
        this.d = d;
    }
}
