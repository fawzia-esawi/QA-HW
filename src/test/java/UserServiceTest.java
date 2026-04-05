import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;


@DisplayName("User Service Class Test")
class UserServiceTest {
    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
   @DisplayName("Test Valid Email")
   @Test
    void isValidEmailValid() {
        UserService user=new UserService();
        assertTrue(user.isValidEmail("Fawzia@123.com"));
    }

    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test invalid authenticate ")
    @ParameterizedTest
    @CsvSource({
            "Fawzia,12345",
            "123,1245",
            "@3ddd,1245"
    })
    void authenticateInvalid(String name,String password) {
        UserService user=new UserService();
        assertFalse(user.authenticate(name, password));
    }

    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test invalid authenticate ")
    @Test
    void authenticateValid() {
        UserService user=new UserService();
        assertTrue(user.authenticate("admin", "1234"));
    }

}