public class RecipeBook {

    private Recipe [] recipeArray;

    private final int NUM_RECIPES = 4;


    public RecipeBook() {
        recipeArray = new Recipe[NUM_RECIPES];
    }


    public synchronized Recipe[] getRecipes() {
        return recipeArray;
    }

    public synchronized boolean addRecipe(Recipe r) {
        //Assume recipe doesn't exist in the array until
        //find out otherwise
        boolean exists = false;
        //Check that recipe doesn't already exist in array
        for (int i = 0; i < recipeArray.length; i++ ) {
            if (r.equals(recipeArray[i])) {
                exists = true;
            }
        }
        //Assume recipe cannot be added until find an empty
        //spot
        boolean added = false;
        //Check for first empty spot in array
        if (!exists) {
            for (int i = 0; i < recipeArray.length && !added; i++) {
                if (recipeArray[i] == null) {
                    recipeArray[i] = r;
                    added = true;
                }
            }
        }
        return added;
    }


    public synchronized String deleteRecipe(int recipeToDelete) {
        if (recipeArray[recipeToDelete] != null) {
            String recipeName = recipeArray[recipeToDelete].getName();
            recipeArray[recipeToDelete] = new Recipe();
            return recipeName;
        } else {
            return null;
        }
    }


    public synchronized String editRecipe(int recipeToEdit, Recipe newRecipe) {
        if (recipeArray[recipeToEdit] != null) {
            String recipeName = recipeArray[recipeToEdit].getName();
            newRecipe.setName("");
            recipeArray[recipeToEdit] = newRecipe;
            return recipeName;
        } else {
            return null;
        }
    }

}
