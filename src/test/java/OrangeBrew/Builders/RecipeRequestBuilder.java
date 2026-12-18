package OrangeBrew.Builders;

import OrangeBrew.Data.*;
import net.datafaker.Faker;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RecipeRequestBuilder {
    private final Faker FAKER = new Faker();
    private final TestData TEST_DATA = new TestData();
    private RecipeRequest request = new RecipeRequest();


    public RecipeRequestBuilder withName (String name) {
        request.name = name;
        return this;
    }
    public RecipeRequestBuilder withNotes (String notes) {
        request.notes = notes;
        return this;
    }
    public RecipeRequestBuilder withStyle (String style) {
        request.style = style;
        return this;
    }
    public RecipeRequestBuilder withBatchSize (int batchSize) {
        request.batchSize = batchSize;
        return this;
    }
    public RecipeRequestBuilder withBoilTime (int  boilTime) {
        request.boilTime = boilTime;
        return this;
    }
    public RecipeRequestBuilder withMashSteps (Set<MashStep> mashSteps) {
        request.mashSteps = mashSteps;
        return this;
    }
    public RecipeRequestBuilder withIngredients (List<Ingredient> ingredients) {
        request.ingredients = ingredients;
        return this;
    }
    public RecipeRequestBuilder withHopAdditions (List<HopAddition> hopAdditions) {
        request.hopAdditions = hopAdditions;
        return this;
    }
    public RecipeRequest build(){
        return request;
    }

    public RecipeRequestBuilder(){

        request.name = "[Test]" + FAKER.selection().oneOf(TEST_DATA.recipeNames);
        request.style = "[Test]" + FAKER.selection().oneOf(TEST_DATA.recipeStyles);
        request.notes = "[Test]" + FAKER.selection().oneOf(TEST_DATA.recipeNotes);
        request.batchSize = FAKER.random().nextInt(10,500);
        request.boilTime = FAKER.random().nextInt(10,500);
        request.mashSteps = MashStepBuilder.buildMashSteps(FAKER.random().nextInt(1,5));
        request.ingredients = IngredientBuilder.getIngredientList(FAKER.random().nextInt(1,5));
        Ingredient hop = new HopIngredientBuilder().build();
        request.ingredients.add(hop);
        request.hopAdditions = HopAdditionBuilder.buildHopAdditions(hop, request.boilTime, FAKER.random().nextInt(1, 5));


    }

    static void main() {
        RecipeRequestBuilder builder = new RecipeRequestBuilder();
        RecipeRequest request = builder.build();
        System.out.println(request.toString());
    }

}
