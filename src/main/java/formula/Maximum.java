package formula;

public class Maximum implements Formula {
    private Formula[] formulas;

    public Maximum(Formula[] formulas) {
        this.formulas = formulas;
    }

    @Override
    public String asString() {
        StringBuilder s = new StringBuilder("max(");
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
        double max = formulas[0].asValue();
        for (int i = 1; i < formulas.length; i++) {
            max = Math.max(max, formulas[i].asValue());
        }
        return max;
    }

    @Override
    public String symbol() {
        return "";
    }
}
