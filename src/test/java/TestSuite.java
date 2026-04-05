
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;


@Suite
@SelectClasses(value = {CalculatorTest.class,ProductTest.class,RecipeBookTest.class,UserServiceTest.class})
public class TestSuite {
}
