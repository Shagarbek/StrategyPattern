package strategy;

public class BoilingStrategy implements CookingStrategy {
    @Override
    public void cook(String dishName) {
        System.out.println("Boiling the " + dishName + " until tender.");
    }
}
