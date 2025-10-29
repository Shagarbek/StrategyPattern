🍽️ Restaurant Cooking Strategy (Strategy Pattern Example)
📖 Overview

This project demonstrates the Strategy Design Pattern using the example of a restaurant that can prepare dishes using different cooking methods — frying, boiling, or baking.

The Strategy Pattern allows an object (in this case, Restaurant) to change its behavior (cooking method) at runtime by switching between different strategy implementations.

🧩 Structure

Package: strategy

strategy
│
├── CookingStrategy.java       // Strategy interface
├── FryingStrategy.java        // Concrete strategy – frying
├── BoilingStrategy.java       // Concrete strategy – boiling
├── BakingStrategy.java        // Concrete strategy – baking
└── Restaurant.java            // Context using a cooking strategy
Main.java                      // Application entry point

💡 Pattern Explanation
1. Strategy Interface
public interface CookingStrategy {
    void cook(String dishName);
}


Defines a common method cook() for all cooking strategies.

Each cooking method (frying, boiling, baking) implements this interface differently.

2. Concrete Strategies

Each class represents a different way to prepare a dish.

Example — FryingStrategy:

public class FryingStrategy implements CookingStrategy {
    @Override
    public void cook(String dishName) {
        System.out.println("Frying the " + dishName + " to perfection.");
    }
}


Other strategies:

BoilingStrategy — simulates boiling the dish.

BakingStrategy — simulates baking in an oven.

3. Context Class — Restaurant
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


Holds a reference to a CookingStrategy.

Uses it to prepare dishes.

The strategy can be changed dynamically at runtime.

4. Main Class — Example Usage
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


Program output:

Frying the Chicken to perfection.
Boiling the Pasta until tender.
Baking the Cake in the oven.

⚙️ Key OOP & Clean Code Principles

Encapsulation: Each strategy hides its internal cooking logic.

Open/Closed Principle: New cooking methods can be added without modifying existing code.

Dependency Inversion: The Restaurant depends on an interface, not concrete implementations.

Clean Code: Meaningful class and method names, short methods, and single responsibility per class.

🧠 Theoretical Questions

What is the main purpose of the Strategy pattern?
→ To define a family of algorithms (strategies), encapsulate each one, and make them interchangeable at runtime.

What OOP principle does the Strategy pattern support?
→ It supports the Open/Closed Principle and Dependency Inversion Principle.

How would you add a new cooking method, for example, Grilling?
→ Create a new class GrillingStrategy that implements CookingStrategy, then use it with restaurant.setCookingStrategy(new GrillingStrategy()).

✅ Summary

This project shows how the Strategy Pattern helps make code flexible, maintainable, and easy to extend.
In a real restaurant management system, the same concept could be used for payment strategies, serving styles, or even menu recommendation algorithms.
