package OrangeBrew.Builders;

import OrangeBrew.Data.RecipeRequest;
import OrangeBrew.Data.HopAddition;
import OrangeBrew.Data.Ingredient;
import OrangeBrew.Data.MashStep;

import java.util.ArrayList;

public class RecipeBuilder {

    private final RecipeRequest request = new RecipeRequest();

    public RecipeBuilder() {
        request.ingredients = new ArrayList<Ingredient>();
//        request.mashSteps = new ArrayList<MashStep>();
        request.hopAdditions = new ArrayList<HopAddition>();
        request.name = "Default Builder Name";
        request.style = "Default Builder Style";
        request.notes = "Default Builder Notes";
        request.boilTime = 50;
        request.batchSize = 100;
    }

    public RecipeBuilder withName(String name) {
        request.name = name;
        return this;
    }

    public RecipeBuilder withStyle(String style) {
        request.style = style;
        return this;
    }

    public RecipeBuilder addIngredient(Ingredient ingredient) {
        request.ingredients.add(ingredient);
        return this;
    }

    public RecipeBuilder addMashStep(MashStep mashStep) {
        request.mashSteps.add(mashStep);
        return this;
    }

    public RecipeBuilder addHopAddition(HopAddition hopAddition) {
        request.hopAdditions.add(hopAddition);
        return this;
    }

    public RecipeBuilder withBatchSize(int batchSize) {
        request.batchSize = batchSize;
        return this;
    }

    public RecipeBuilder withBoilTime(int boilTime) {
        request.boilTime = boilTime;
        return this;
    }

    public RecipeBuilder withNotes(String notes) {
        request.notes = notes;
        return this;
    }

    public RecipeRequest build() {
        return request;
    }

}
