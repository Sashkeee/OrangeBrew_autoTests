package OrangeBrew.Data;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Set;

public class RecipeRequest {
    public String name;
    public String style;
    public String notes;
    @JsonProperty("batch_size")
    public int batchSize;
    @JsonProperty("boil_time")
    public int boilTime;
    public List<Ingredient> ingredients;
    @JsonProperty ("mash_steps")
    public Set<MashStep> mashSteps;
    @JsonProperty ("hop_additions")
    public List<HopAddition> hopAdditions;
    public double og;
    public double fg;
    public double ibu;
    public double abv;

    @Override
    public String toString() {
        return "CreateRecipeRequest{" +
                "\n  name='" + name + '\'' +
                ",\n  style='" + style + '\'' +
                ",\n  notes='" + notes + '\'' +
                ",\n  batchSize=" + batchSize +
                ",\n  boilTime=" + boilTime +
                ",\n  ingredients=" + ingredients +
                ",\n  mashSteps=" + mashSteps +
                ",\n  hopAdditions=" + hopAdditions +
                ",\n  og=" + og +
                ",\n  fg=" + fg +
                ",\n  ibu=" + ibu +
                ",\n  abv=" + abv +
                "\n}";
    }
}
