package strategy;

public class BakingStrategy implements CookingStrategy {
    @Override
    public void cook(String dishName) {
        System.out.println("Baking the " + dishName + " in the oven.");
    }
}
