package expressivo;

import static org.junit.Assert.*;
import org.junit.Test;

public class ExpressionTest {

    @Test
    public void testNumberLiteral() {
        Expression n1 = new NumberLiteral(5);
        Expression n2 = new NumberLiteral(5.0);
        Expression n3 = new NumberLiteral(7);
        assertEquals(n1, n2);
        assertNotEquals(n1, n3);
        assertEquals(n1.hashCode(), n2.hashCode());
    }

    @Test
    public void testVariable() {
        Expression x1 = new Variable("x");
        Expression x2 = new Variable("x");
        Expression y = new Variable("y");
        assertEquals(x1, x2);
        assertNotEquals(x1, y);
        assertEquals(x1.hashCode(), x2.hashCode());
    }

    @Test
    public void testBinaryOperation() {
        Expression e1 = new BinaryOperation("+", new NumberLiteral(1), new Variable("x"));
        Expression e2 = new BinaryOperation("+", new NumberLiteral(1), new Variable("x"));
        Expression e3 = new BinaryOperation("+", new Variable("x"), new NumberLiteral(1));
        assertEquals(e1, e2);
        assertNotEquals(e1, e3);
        assertEquals(e1.hashCode(), e2.hashCode());
        assertTrue(e1.toString().contains("1"));
        assertTrue(e1.toString().contains("x"));
    }
}
