package formula.extension;

import formula.Formula;

public class Sum extends VariadicOperator  {
//    Exercice 1
//    private Formula left,right;
//
//    public Sum(Formula left, Formula right) {
//        this.left=left;
//        this.right=right;
//    }
//
//    @Override
//    public String asString() {
//        return "( " +left.asString()+" + "+right.asString() +" )";
//    }
//
//    @Override
//    public Double asValue() {
//        return this.left.asValue() + this.right.asValue();
//    }



    private Formula[] formulas;

    public Sum(Formula... formulas) {
        super(formulas);//les trois point pour dire que soit vous utilisez un tableau soit plusieurs argumments
    }

//
//    @Override
//    public Double asValue() {
//        double result = 0;
//        // Multiply the values of each formula
//        for (Formula formula : formulas) {
//            result = cumulativeValue(result, formula.asValue());
//        }
//        return result;
//    }

    @Override
    public String symbol() {
        return "+";
    }



    public double initialValue() {
        return 0; // Valeur initiale pour la somme
    }


    public double cumulativeValue(double accumulator, double value) {
        return accumulator + value; // Addition cumulée pour la somme
    }


}
