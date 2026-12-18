package OrangeBrew.Tests.UiTests;

import OrangeBrew.Data.User;
import OrangeBrew.Data.TestData;
import OrangeBrew.Pages.HomePage;
import OrangeBrew.Pages.LoginPage;
import OrangeBrew.Steps.UiAuthSteps;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Allure;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class AuthTest {

    UiAuthSteps uiAuthSteps = new UiAuthSteps();
    LoginPage loginPage = new LoginPage();
    TestData testData = new TestData();
    User user = new User();
    String userName;


    @BeforeAll
    static void beforeAll() {
        AllureSelenide allureSelenide = new AllureSelenide();
        SelenideLogger.addListener("allureListener", allureSelenide);
        allureSelenide.includeSelenideSteps(true);
        allureSelenide.savePageSource(true);


    }

    @BeforeEach
    void beforeEach() {
        user = user.getUser();
        userName = user.getName();
        loginPage = new LoginPage();
        testData = new TestData();
        uiAuthSteps.openRegistrationAsGuest();

    }

    @ParameterizedTest
    @ValueSource(strings = {"wrong-one", "wrong-two"})
    @DisplayName ("Авторизация с некорректным паролем")
    public void invalidPasswordLogin(String password) {
        Allure.step("Открыть страницу авторизации", () -> {
            loginPage.open(testData.loginPageURL);});
        Allure.step("Ввести валидный логин", () -> {
            loginPage.enterUsername(testData.validUsername);});
        Allure.step("Ввести неверный пароль", () -> {
            loginPage.enterPassword(password);});
        loginPage.logIn();
        Allure.step("Проверить сообщение об ошибке ", () -> {
            loginPage.invalidCredentialsShows();});
    }
    @Test
    @DisplayName ("Позитивная авторизация пользователем")
    public void logsInWithValidCredentials() {
        uiAuthSteps.openRegistrationAsGuest();
        loginPage.open(testData.loginPageURL);
        HomePage homePage = loginPage.login(testData.validUsername, testData.validPassword);
        homePage.shouldBeOpened(testData.validUsername);
    }







}
