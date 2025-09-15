
package calculator;


import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class CalculatorTest {
    private Calculator calc;
    
    @Before
    public void setUp(){
        calc = new Calculator();
    }
        
   
    @Test
    public void testAdd() {
        System.out.println("add");
        assertEquals(8, calc.add(5, 3));
    }

    /**
     * Test of sub method, of class Calculator.
     */
    @Test
    public void testSub() {
        System.out.println("sub");
        assertEquals(2, calc.sub(5, 3));
    }

    /**
     * Test of multiply method, of class Calculator.
     */
    @Test
    public void testMultiply() {
        System.out.println("multiply");
        assertEquals(15, calc.multiply(5, 3));
    }

    /**
     * Test of devide method, of class Calculator.
     */
    @Test
    public void testDevide() {
        System.out.println("devide");
        assertEquals(2.5, calc.devide(5, 2),0.0001); //Tolerance
    }

    /**
     * Test of IsEven method, of class Calculator.
     */
    @Test
    public void testIsEven() {
        System.out.println("IsEven");
        assertEquals(true, calc.IsEven(10));
    }

    /**
     * Test of IsPrime method, of class Calculator.
     */
    @Test
    public void testIsPrime() {
        System.out.println("IsPrime");
        assertEquals(false, calc.IsPrime(1));
        assertEquals(false, calc.IsPrime(9));
        assertEquals(false, calc.IsPrime(8));
    }
    
}
