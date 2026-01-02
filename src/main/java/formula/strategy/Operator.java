package formula.strategy;

public interface Operator {
    // Méthode abstraite pour obtenir le symbole spécifique
    public String symbol();

    // Méthode  pour obtenir la valeur initiale
    public  double initialValue();

    // Méthode abstraite pour obtenir la valeur cumulée
    public  double cumulativeValue(double accumulator, double value);
}
