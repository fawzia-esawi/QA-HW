import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.concurrent.TimeUnit;

@Execution(value = ExecutionMode.CONCURRENT)
@DisplayName("Calculator Class Test")
class CalculatorTest {
    @Order(1)
    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @ParameterizedTest
    @CsvSource({
    "2,2,4",
    "-1,1,0",
    "-1,-2,-3"
    })
    @DisplayName("Test Addition with input valid")
    void addValid(int a ,int b,int expected) {
        Calculator calc = new Calculator();
        assertEquals(expected, calc.add(a,b));
    }

    @Order(4)
    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test divide with input valid")
    @Test
    void divideInvalid() {
        Calculator calc = new Calculator();
        assertThrows(ArithmeticException.class,()->calc.divide(2,0));
        assertEquals(6, calc.add(2,2,2));

    }

    @Order(2)
    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test factorial with input valid")
    @Test
    void factorialValid() {
        Calculator calc = new Calculator();
        assertEquals(2, calc.factorial(2));

    }

    @Order(3)
    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test factorial with input invalid")
    @Test
    void factorialInvalid() {
        Calculator calc = new Calculator();
        assertThrows(IllegalArgumentException.class,()->calc.factorial(-5));
    }
}