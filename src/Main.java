import strategy.*;

public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        restaurant.setCookingStrategy(new FryingStrategy());
        System.out.println(restaurant.prepareDish("Chicken"));

        restaurant.setCookingStrategy(new BoilingStrategy());
        System.out.println(restaurant.prepareDish("Pasta"));

        restaurant.setCookingStrategy(new BakingStrategy());
        System.out.println(restaurant.prepareDish("Cake"));
    }
}
