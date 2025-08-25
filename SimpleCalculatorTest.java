import org.junit.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleCalculatorTest {

    @org.junit.jupiter.api.Test
    @Test
    public void testAddition() {
        SimpleCalculator calculator =new SimpleCalculator();
        assertEquals(4.0,calculator.addition(2.0,2.0));
    }
    @Test
    public void testSubtraction(){
        SimpleCalculator calculator = new SimpleCalculator();
        assertEquals(4.0,calculator.subtraction(8.0,4.0));
    }
    @Test
    public void testMultiplication(){
        SimpleCalculator calculator = new SimpleCalculator();
        assertEquals(4.0,calculator.multiplication(2.0,2.0));
    }
    @Test
    public void testDivision(){
        SimpleCalculator calculator = new SimpleCalculator();
        assertEquals(2.0,calculator.divide(6.0,3.0));
    }
    @Test
    public void testDivideByZero(){
        SimpleCalculator calculator=new SimpleCalculator();
        assertThrows(ArithmeticException.class,()-> calculator.divide(5.0,0.0));
    }

}