package creational.builder;

// Product class
class Pizza {
    private String size;
    private boolean cheese;
    private boolean pepperoni;
    private boolean mushrooms;

    // Private constructor - only Builder can create Pizza
    private Pizza(PizzaBuilder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.mushrooms = builder.mushrooms;
    }

    @Override
    public String toString() {
        return "Pizza [size=" + size + ", cheese=" + cheese +
                ", pepperoni=" + pepperoni + ", mushrooms=" + mushrooms + "]";
    }

    // Builder class
    static class PizzaBuilder {
        private String size;
        private boolean cheese = false;
        private boolean pepperoni = false;
        private boolean mushrooms = false;

        // Required parameter
        PizzaBuilder(String size) {
            this.size = size;
        }

        // Optional parameters - return this for chaining
        PizzaBuilder addCheese() {
            this.cheese = true;
            return this;
        }

        PizzaBuilder addPepperoni() {
            this.pepperoni = true;
            return this;
        }

        PizzaBuilder addMushrooms() {
            this.mushrooms = true;
            return this;
        }

        // Build the final product
        Pizza build() {
            return new Pizza(this);
        }
    }
}

public class Builder {
    public static void main(String[] args) {
        // Simple pizza
        Pizza simplePizza = new Pizza.PizzaBuilder("Medium")
                .addCheese()
                .build();
        System.out.println(simplePizza);
        // Fully loaded pizza
        Pizza deluxePizza = new Pizza.PizzaBuilder("Large")
                .addCheese()
                .addPepperoni()
                .addMushrooms()
                .build();
        System.out.println(deluxePizza);
    }
}