package expressivo;

import java.util.*;

// inside Expression interface or as Expression.java static method
public interface Expression {
    // existing methods
    @Override String toString();
    @Override boolean equals(Object obj);
    @Override int hashCode();

    /**
     * Parse a string into an Expression AST.
     */
    static Expression parse(String input) {
        // For now, a simple placeholder parser (numbers, variables, +, -)
        // Full parser requires recursive descent or shunting-yard algorithm.
        input = input.replaceAll("\\s+", ""); // remove whitespace
        if (input.matches("\\d+(\\.\\d+)?")) { // number
            return new NumberLiteral(Double.parseDouble(input));
        } else if (input.matches("[A-Za-z]+")) { // variable
            return new Variable(input);
        } else if (input.contains("+")) { // very simple handling
            String[] parts = input.split("\\+", 2);
            return new BinaryOperation("+", parse(parts[0]), parse(parts[1]));
        } else if (input.contains("-")) { // simple subtraction
            String[] parts = input.split("-", 2);
            return new BinaryOperation("-", parse(parts[0]), parse(parts[1]));
        }
        throw new IllegalArgumentException("Cannot parse expression: " + input);
    }
}
