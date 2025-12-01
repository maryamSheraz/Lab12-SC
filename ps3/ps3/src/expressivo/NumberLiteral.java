package expressivo;

/**
 * Represents a numeric literal in an expression.
 */
public class NumberLiteral implements Expression {
    private final double value;

    public NumberLiteral(double value) {
        this.value = value;
        checkRep();
    }

    private void checkRep() {
        // No additional checks needed for number
    }

    @Override
    public String toString() {
        return Double.toString(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof NumberLiteral)) return false;
        NumberLiteral other = (NumberLiteral) obj;
        return Double.compare(this.value, other.value) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(value);
    }
}
