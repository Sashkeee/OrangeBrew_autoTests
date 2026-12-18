package OrangeBrew.Builders;

import OrangeBrew.Data.HopAddition;
import OrangeBrew.Data.Ingredient;
import net.datafaker.Faker;

import java.util.List;

public class HopIngredientBuilder {
    private final Ingredient ingredient;
    private static final String type = "Хмель";
    private static final String unit = "г";
    private static final List<String> hopNames = List.of("Жатецкий", "Каскад", "Цитра", "Амарило");

    public HopIngredientBuilder() {
        Faker faker = new Faker();
        ingredient = new Ingredient();
        ingredient.amount = faker.random().nextInt(20, 100);
        ingredient.unit = unit;
        ingredient.type = type;
        ingredient.name = faker.selection().oneOf(hopNames);
        ingredient.ingredientId = String.valueOf(faker.random().nextInt(1, 500));
    }

    public HopIngredientBuilder withAmount(int amount){
        ingredient.amount = amount;
        return this;
    }
    public HopIngredientBuilder withName(String name){
        ingredient.name = name;
        return this;
    }

    public Ingredient build() {
        return ingredient;
    }

    static void main() {
        Ingredient ingredient = new HopIngredientBuilder().build();
        System.out.println(ingredient);
        List<HopAddition> list = HopAdditionBuilder.buildHopAdditions(ingredient, 60, 3);
        for (HopAddition hopAddition : list) {
            System.out.println(hopAddition);
        }
    }
}
