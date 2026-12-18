package OrangeBrew.Pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class BrewingPage {

public SelenideElement heading(){
    return Selenide.$("header>h1");
}

public NewRecipePage newRecipeFromBigButton(){
    Selenide.$("[href='/brewing/recipes/new']").click();
    return new NewRecipePage();
}
public SelenideElement setNewRecipeName(String recipeName){
    return Selenide.$("input[placeholder='Напр: Жигулевское']").setValue(recipeName);
}
public SelenideElement setNewStyleName(String styleName){
    return Selenide.$("input[placeholder='Напр: American IPA']").setValue(styleName);
}
public SelenideElement setNewWaterValue(double value){
    return Selenide.$("div:nth-of-type(1) > input[type='number']")
            .setValue(String.valueOf(value));
}
public SelenideElement setBoilingTime(double value){
    return Selenide.$("div:nth-of-type(2) > input[type='number']")
            .setValue(String.valueOf(value));
}
public void saveRecipe(){
    Selenide.$(".recipe-save-actions > button:nth-of-type(2)").click();
}
public void findRecipe(String recipeName){
    Selenide.$$("h3").findBy(Condition.exactTextCaseSensitive(recipeName))
            .shouldBe(Condition.visible);
}
public void deleteRecipe(String recipeName){
    String deleteSelector = ".recipe-card:has(button[aria-label='Выбрать рецепт "
            + recipeName
            + "']) button[aria-label='Удалить рецепт']";
    Selenide.$(deleteSelector).click();
    Selenide.confirm();
}
public void shouldNotContainRecipe(String recipeName){
    Selenide.$$("h3").findBy(Condition.exactTextCaseSensitive(recipeName))
            .shouldNot(Condition.exist);
}
public void shouldBeOpened(){
    heading().shouldBe(Condition.visible)
            .shouldHave(Condition.exactTextCaseSensitive("Пивоварение"));
}




}
