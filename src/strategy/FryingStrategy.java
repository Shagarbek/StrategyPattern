package strategy;

public class FryingStrategy implements CookingStrategy {
    @Override
    public String cook(String dishName) {
        return "Frying the " + dishName + " to perfection.";
    }
}
