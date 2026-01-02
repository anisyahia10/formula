package formula.extension;

import formula.Formula;

public abstract class VariadicOperator implements Formula {
    protected Formula[] formulas;

    public VariadicOperator(Formula[] formulas) {
        this.formulas = formulas;
    }

    @Override
    public String asString() {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < formulas.length; i++) {
            s.append(formulas[i].asString());
            if (i < formulas.length - 1) {
                s.append(" ").append(symbol()).append(" ");
            }
        }
        return "(" + s.toString() + ")";
    }

    @Override
    public Double asValue() {
        double result = initialValue();
        for (Formula formula : formulas) {
            result = cumulativeValue(result, formula.asValue());
        }
        return result;
    }

    // Méthode abstraite pour obtenir le symbole spécifique
    public abstract String symbol();

    // Méthode abstraite pour obtenir la valeur initiale
    protected abstract double initialValue();

    // Méthode abstraite pour obtenir la valeur cumulée
    protected abstract double cumulativeValue(double accumulator, double value);
}
