package operationPackage;

import java.io.Serializable;
public class Operation implements Serializable {
    private static final long serialVersionUID = 1L;
    private final double operande1;
    private final double operande2;
    private final String operateur;
    public Operation(double operande1, String operateur, double operande2) {
        this.operande1 = operande1;
        this.operande2 = operande2;
        this.operateur = operateur;
    }
    public double getOperande1() { return operande1; }
    public double getOperande2() { return operande2; }
    public String getOperateur() { return operateur; }

    @Override
    public String toString() {
        return operande1 + " " + operateur + " " + operande2;
    }
}