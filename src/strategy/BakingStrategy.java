package strategy;

public class BakingStrategy implements CookingStrategy {
    @Override
    public String cook(String dishName) {
        return "Baking the " + dishName + " in the oven.";
    }
}
