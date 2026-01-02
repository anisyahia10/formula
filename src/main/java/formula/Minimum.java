package formula;

public class Minimum implements Formula {
    private Formula[] formulas;

    public Minimum(Formula[] formulas) {
        this.formulas = formulas;
    }

    @Override
    public String asString() {
        StringBuilder s = new StringBuilder("min(");
        for (int i = 0; i < formulas.length; i++) {
            s.append(formulas[i].asString());
            if (i < formulas.length - 1) {
                s.append(", ");
            }
        }
        s.append(")");
        return s.toString();
    }

    @Override
    public Double asValue() {
        double min = formulas[0].asValue();
        for (int i = 1; i < formulas.length; i++) {
            min = Math.min(min, formulas[i].asValue());
        }
        return min;
    }

    @Override
    public String symbol() {
        return "";
    }
}
