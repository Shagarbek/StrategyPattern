package strategy;

public class Restaurant {
    private CookingStrategy cookingStrategy;

    public void setCookingStrategy(CookingStrategy cookingStrategy) {
        this.cookingStrategy = cookingStrategy;
    }

    public void prepareDish(String dishName) {
        if (cookingStrategy == null) {
            throw new IllegalStateException("No cooking strategy selected!");
        }
        cookingStrategy.cook(dishName);
    }
}
