package OrangeBrew.Data;

public class Ingredient {
    public String ingredientId;
    public String name;
    public double amount;
    public String unit;
    public String type;

    public Ingredient withName(String name) {
        this.name=name;
        return this;
    }
    public Ingredient withAmount(double amount) {
        this.amount=amount;
        return this;
    }
    public Ingredient withIngredientId(String Id) {
        this.ingredientId=Id;
        return this;
    }
    public Ingredient withUnit(String unit) {
        this.unit=unit;
        return this;
    }
    public Ingredient withType(String type) {
        this.type=type;
        return this;
    }


    public Ingredient createSolodKurskiy() {
        this.name = "Kurskiy";
        this.amount = 10.0;
        this.unit = "кг";
        this.type = "Солод";
        this.ingredientId = "65";
        return this;
    }
    public Ingredient createSolodMunic() {
        this.name = "Munic";
        this.amount = 20.0;
        this.unit = "кг";
        this.type = "Солод";
        this.ingredientId = "66";
        return this;
    }
    public Ingredient createSolodCaraBlond() {
        this.name = "Cara Blond";
        this.amount = 30.0;
        this.unit = "кг";
        this.type = "Солод";
        this.ingredientId = "67";
        return this;
    }
    public Ingredient createSafUS05() {
        this.name = "US-05";
        this.amount = 15.0;
        this.unit = "г";
        this.type = "Дрожжи";
        this.ingredientId = "90";
        return this;
    }
    public Ingredient createSafWB05() {
        this.name = "WB-05";
        this.amount = 10.0;
        this.unit = "г";
        this.type = "Дрожжи";
        this.ingredientId = "91";
        return this;
    }


    @Override
    public String toString() {
        return "Ingredient{" +
                "ingredientId='" + ingredientId + '\'' +
                ", name='" + name + '\'' +
                ", amount=" + amount +
                ", unit='" + unit + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}

