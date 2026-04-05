import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;


@DisplayName("Product Class Test")
class ProductTest {

    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test generation instance with input valid")
    @Test
    void ProductValid(){
        Product product=new Product("Fawzia",200);
        assertEquals("Fawzia" ,product.getName());
        assertEquals(200 ,product.getPrice());
    }


    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
   @DisplayName("Test generation instance with input invalid")
   @Test
    void ProductInvalid(){
        assertThrows(IllegalArgumentException.class, () -> { new Product("Fawzia",-200);});
    }



    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test apply discount with input valid")
    @Test
    void applyDiscountValid() {
        Product product=new Product("Fawzia",200);
        product.applyDiscount(40);
        assertEquals(40,product.getDiscount());

    }



    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test apply discount with input invalid")
    @ParameterizedTest
    @ValueSource(ints = {60,-20})
    void applyDiscountInvalid(int discount) {
        Product product=new Product("Fawzia",200);
        assertThrows(IllegalArgumentException.class, ()-> product.applyDiscount(discount));
    }



    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test return final price with input valid")
   @Test
    void getFinalPrice() {
       Product product=new Product("Fawzia",200);
       product.applyDiscount(50);
       assertEquals(100,product.getFinalPrice());
    }



    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test return name with input valid")
   @Test
    void getName() {
       Product product=new Product("Fawzia",200);
       assertEquals("Fawzia",product.getName());
    }



    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test return  price with input valid")
   @Test
    void getPrice() {
        Product product=new Product("Fawzia",200);
        assertEquals(200,product.getPrice());
    }



    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test return discount with input valid")
    @Test
    void getDiscount() {
        Product product=new Product("Fawzia",200);
        product.applyDiscount(50);
        assertEquals(50,product.getDiscount());
    }
}