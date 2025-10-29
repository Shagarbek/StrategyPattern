package strategy;

public class BoilingStrategy implements CookingStrategy {
    @Override
    public String cook(String dishName) {
        return "Boiling the " + dishName + " until tender.";
    }
}
