package strategy;

public class Restaurant {
    private CookingStrategy cookingStrategy;

    public void setCookingStrategy(CookingStrategy cookingStrategy) {
        this.cookingStrategy = cookingStrategy;
    }

    public String prepareDish(String dishName) {
        if (cookingStrategy == null) {
            throw new IllegalStateException("No cooking strategy selected!");
        }
        return cookingStrategy.cook(dishName);
    }
}
