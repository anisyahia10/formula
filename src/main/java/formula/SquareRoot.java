package formula;

public class SquareRoot implements Formula {
    private Formula formula;

    public SquareRoot(Formula formula) {
        this.formula = formula;
    }

    @Override
    public String asString() {
        return "√" + formula.asString();
    }

    @Override
    public Double asValue() {
        return Math.sqrt(formula.asValue());
    }

    @Override
    public String symbol() {
        return "";
    }
}

