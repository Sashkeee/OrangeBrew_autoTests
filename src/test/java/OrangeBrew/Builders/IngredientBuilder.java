package OrangeBrew.Builders;

import OrangeBrew.Data.Ingredient;
import net.datafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class IngredientBuilder {
    private final Ingredient ingredient;
    private final Faker faker = new Faker();
    private static final List<Supplier<Ingredient>> SUPPLIERS =
            List.of(() -> new Ingredient().createSolodCaraBlond(),
                    () -> new Ingredient().createSolodKurskiy(),
                    () -> new Ingredient().createSolodMunic(),
                    () -> new Ingredient().createSafWB05(),
                    () -> new Ingredient().createSafUS05());

    public IngredientBuilder() {

        ingredient = faker.selection().oneOf(SUPPLIERS).get();

    }

    public Ingredient build() {
        return this.ingredient;
    }

    public IngredientBuilder withName(String name) {
        ingredient.withName(name);
        return this;
    }

    public IngredientBuilder withAmount(double amount) {
        ingredient.withAmount(amount);
        return this;
    }

    public IngredientBuilder withIngredientId(String Id) {
        ingredient.withIngredientId(Id);
        return this;
    }

    public IngredientBuilder withUnit(String unit) {
        ingredient.withUnit(unit);
        return this;
    }

    public IngredientBuilder withType(String type) {
        ingredient.withType(type);
        return this;
    }

    public static List<Ingredient> getIngredientList (int count) {
        List<Ingredient> ingredients = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            ingredients.add(new IngredientBuilder().build());
        }
        return ingredients;
    }

    static void main() {
        System.out.println(new IngredientBuilder().build());

    }
}
