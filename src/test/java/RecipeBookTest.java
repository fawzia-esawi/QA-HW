import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;



@DisplayName(" Recipe Book Class Test")
class RecipeBookTest {
        private RecipeBook recipeBook;
        private Recipe recipe1;
        private Recipe recipe2;
    @BeforeAll
    static void initAll() {
        System.out.println("Starting Test Class RecipeBook ");
    }
    @BeforeEach
     void initEach() throws RecipeException {
          System.out.println("Two recipes were created before tets case ");
          recipeBook = new RecipeBook();

          recipe1 = new Recipe();
          recipe1.setName("Coffee");
          recipe1.setPrice("50");

          recipe2 = new Recipe();
          recipe2.setName("Tea");
          recipe2.setPrice("30");
     }
    @AfterEach
    void finishEach() throws RecipeException {
        System.out.println("Test case finished");
    }
    @AfterAll
    static void finishAll() {
        System.out.println(" All Tests Completed ");
    }






    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test return the correct recipe at the specified index")
    @Test
   void getRecipes()  {
        recipeBook.addRecipe(recipe1);
        assertEquals(recipe1, recipeBook.getRecipes()[0]);
    }

    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test return true when a new unique recipe is added")
    @ParameterizedTest
    @CsvSource({
            "Coffee, 50",
            "Tea, 30"
    })
    void addRecipe(String name, String price) throws RecipeException {
        RecipeBook recipeBooks = new RecipeBook();
        Recipe recipe = new Recipe();
        recipe.setName(name);
        recipe.setPrice(price);
        assertTrue(recipeBooks.addRecipe(recipe));
    }

    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test return the deleted recipe name when delete is successful")
    @Test
    void deleteRecipe()  {
        recipeBook.addRecipe(recipe1);
        assertEquals(recipe1.getName(), recipeBook.deleteRecipe(0));
    }

    @Timeout(value = 600,unit = TimeUnit.MILLISECONDS)
    @DisplayName("Test replace existing recipe with new recipe when edited ")
    @Test
    void editRecipe()  {
        recipeBook.addRecipe(recipe1);
        recipeBook.editRecipe(0, recipe2);
        assertEquals(recipe2, recipeBook.getRecipes()[0]);
    }

// Failing Test
    @Test
    @Disabled("Fix by changing expected value to 'Coffee'")
    void failingTest() {
        Recipe recipe = new Recipe();
        recipe.setName("Coffee");
        assertEquals("Tea", recipe.getName());
    }



}