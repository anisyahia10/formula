package formula.strategy;

import formula.Formula;

public class VariadicOperator implements Formula {

    protected Formula[] formulas;
    protected Operator operator;

    public VariadicOperator (Formula[] formulas, Operator operator) {
        this.formulas = formulas;
        this.operator = operator;
    }


    @Override
    public String asString() {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < formulas.length; i++) {
            s.append(formulas[i].asString());
            if (i < formulas.length - 1) {
                s.append(" ").append(operator.symbol()).append(" ");
            }
        }
        return "(" + s.toString() + ")";
    }

    @Override
    public Double asValue() {
        double result = operator.initialValue();
        for (Formula formula : formulas) {
            result = operator.cumulativeValue(result, formula.asValue());
        }
        return result;
    }

}
