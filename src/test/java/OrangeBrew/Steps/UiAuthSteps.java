package OrangeBrew.Steps;

import OrangeBrew.Data.TestData;
import OrangeBrew.Pages.HomePage;
import OrangeBrew.Pages.LoginPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

public class UiAuthSteps {
    TestData testData = new TestData();

    public void autorization(String userName, String password){
        LoginPage loginPage = new LoginPage();
        HomePage homePage = new HomePage();
        loginPage.open(testData.loginPageURL);
        Selenide.$(".ob-home__tools > span, #login-username").shouldBe(Condition.visible);
        if (Selenide.$("#login-username").exists()) {
            loginPage.login(userName, password);
        }
        homePage.shouldBeOpened(userName);
    }
    public void openRegistrationAsGuest() {
        Selenide.open(testData.homePageURL);
        Selenide.localStorage().removeItem("orangebrew_token");
        Selenide.open(testData.registerPageURL);
    }
}
