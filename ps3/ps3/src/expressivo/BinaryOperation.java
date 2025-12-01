package expressivo;

/**
 * Represents a binary operation (like addition or subtraction).
 */
public class BinaryOperation implements Expression {
    private final String operator;
    private final Expression left;
    private final Expression right;

    public BinaryOperation(String operator, Expression left, Expression right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
        checkRep();
    }

    private void checkRep() {
        if (!(operator.equals("+") || operator.equals("-") || operator.equals("*") || operator.equals("/"))) {
            throw new IllegalArgumentException("Invalid operator: " + operator);
        }
        if (left == null || right == null) {
            throw new IllegalArgumentException("Operands cannot be null");
        }
    }

    @Override
    public String toString() {
        return "(" + left.toString() + " " + operator + " " + right.toString() + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof BinaryOperation)) return false;
        BinaryOperation other = (BinaryOperation) obj;
        return operator.equals(other.operator) &&
               left.equals(other.left) &&
               right.equals(other.right);
    }

    @Override
    public int hashCode() {
        return left.hashCode() * 31 + right.hashCode() * 17 + operator.hashCode();
    }
}
