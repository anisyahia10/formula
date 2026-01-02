package formula.extension;

import formula.Formula;

public class Product extends VariadicOperator{
//    private Formula left,right;
//
//    public Product (Formula left, Formula right) {
//        this.left=left;
//        this.right=right;
//    }
//
//    @Override
//    public String asString() {
//        return "( " +left.asString()+" * "+right.asString() +" )";
//    }
//
//    @Override
//    public Double asValue() {
//        return this.left.asValue() * this.right.asValue();
//    }

    private Formula[] formulas;

    public Product(Formula... formulas) {//les trois point pour dire que soit vous utilisez un tableau soit plusieurs argumments
        super(formulas);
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
//
//    @Override
//    public Double asValue() {
//        double result = 1;
//        // Multiply the values of each formula
//        for (Formula formula : formulas) {
//            result = cumulativeValue(result, formula.asValue());
//        }
//        return result;
//    }

    @Override
    public String symbol() {
        return "*";
    }



    public double initialValue() {
        return 1; // Valeur initiale pour la somme
    }


    public double cumulativeValue(double accumulator, double value) {
        return accumulator * value; // Addition cumulée pour la somme
    }

}
