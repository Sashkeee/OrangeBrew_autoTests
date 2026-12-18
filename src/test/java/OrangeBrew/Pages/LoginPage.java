package OrangeBrew.Pages;

import OrangeBrew.Data.TestData;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

public class LoginPage {

    public void enterUsername(String username){
        Selenide.$("#login-username").setValue(username);
    }
    public void enterPassword(String password){
        Selenide.$("#login-password").setValue(password);
    }
    @Step("Открыть страницу")
    public void open(String url){
        Selenide.open(url);
    }
    @Step("Авторизоваться")
    public HomePage login(String username, String password){
        Selenide.$("#login-username").setValue(username);
        Selenide.$("#login-password").setValue(password);
        Selenide.$("button[type=submit]").click();
        return new HomePage();
    }
    public void authorizatin() {
        LoginPage loginPage = new LoginPage();
        TestData testData = new TestData();
        loginPage.open(testData.loginPageURL);
        HomePage homePage = loginPage.login(testData.validUsername, testData.validPassword);
        homePage.shouldBeOpened(testData.validUsername);
    }
    public void logIn(){
        Selenide.$("button[type=submit]").click();
    }

    public void invalidCredentialsShows(){
        Selenide.$(".auth-error[role='alert']")
                .shouldHave(Condition.exactTextCaseSensitive("Invalid credentials"))
                .shouldBe(Condition.visible);

    }

    }

