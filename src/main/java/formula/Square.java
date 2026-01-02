package formula;

public class Square implements Formula {

    private Formula formula;

    public Square(Variable formula) {
        this.formula=formula;

    }

    @Override
    public String asString() {
        return "( " +formula.asString()+" )2";
    }

    @Override
    public Double asValue() {
        return this.formula.asValue() * this.formula.asValue();
    }

    @Override
    public String symbol() {
        return "";
    }

}
