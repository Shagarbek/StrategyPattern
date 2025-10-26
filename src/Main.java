import strategy.*;

public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        restaurant.setCookingStrategy(new FryingStrategy());
        restaurant.prepareDish("Chicken");

        restaurant.setCookingStrategy(new BoilingStrategy());
        restaurant.prepareDish("Pasta");

        restaurant.setCookingStrategy(new BakingStrategy());
        restaurant.prepareDish("Cake");
    }
}
