package OrangeBrew.Tests.RecipesTests;
import OrangeBrew.Pages.BrewingPage;
import OrangeBrew.Pages.HomePage;
import OrangeBrew.Pages.LoginPage;
import OrangeBrew.Data.TestData;
import OrangeBrew.Pages.NewRecipePage;
import OrangeBrew.Steps.UiAuthSteps;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

public class ValidTests {
    TestData testData = new TestData();
    LoginPage loginPage = new LoginPage();
    HomePage homePage = new HomePage();
    UiAuthSteps uiAuthSteps = new UiAuthSteps();

    @Test
    public void newRecipeRawWDeleteCheck() {
        uiAuthSteps.autorization(testData.validUsername,  testData.validPassword);
        BrewingPage brewingPage = homePage.openBrewery();
        brewingPage.shouldBeOpened();
        NewRecipePage newRecipePage = brewingPage.newRecipeFromBigButton();
        brewingPage.setNewRecipeName(testData.recipeName);
        brewingPage.setNewStyleName(testData.styleName);
        brewingPage.setNewWaterValue(testData.waterValue);
        brewingPage.setBoilingTime(testData.boilingTime);
        brewingPage.saveRecipe();
        brewingPage.findRecipe(testData.recipeName);
        brewingPage.deleteRecipe(testData.recipeName);
        Selenide.sleep(50);
        brewingPage.shouldNotContainRecipe(testData.recipeName);
    }
}
