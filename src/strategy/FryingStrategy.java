package strategy;

public class FryingStrategy implements CookingStrategy {
    @Override
    public void cook(String dishName) {
        System.out.println("Frying the " + dishName + " to perfection.");
    }
}
