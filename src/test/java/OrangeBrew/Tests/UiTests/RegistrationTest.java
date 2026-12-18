package OrangeBrew.Tests.UiTests;

import OrangeBrew.Data.User;
import OrangeBrew.Builders.UserBuilder;
import OrangeBrew.Data.TestData;
import OrangeBrew.Pages.HomePage;
import OrangeBrew.Pages.RegisterPage;
import OrangeBrew.Steps.UiAuthSteps;
import OrangeBrew.Tests.API.Api;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.FieldSource;

import java.util.List;


@Feature("Регистрация")
public class RegistrationTest {
    HomePage homePage = new HomePage();
    TestData testData = new TestData();
    UiAuthSteps uiAuthSteps = new UiAuthSteps();
    RegisterPage registerPage = new RegisterPage();
    Api api = new Api();
    User user = new User();
    String userName;
    static final List<String> listOfValidUserNames = List.of(
            // 10 валидных
            "abc",
            "AlphaUser",
            "USER2026",
            "Ab1",
            "valid"
    );
    static final List<String> listOfInvalidUserNames = List.of(
            "Ася",
            "UserВано",
            "№User",
            "@user",
            "Best-user",
            "User_login",
            "   "
    );
    static final List<String> listOfShortUserPasswords = List.of("", " ", "", "As");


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
        testData = new TestData();
        uiAuthSteps.openRegistrationAsGuest();

    }

    @Test
    @DisplayName("Регистрация с занятый username")
    public void registrationExistUserNameTest(){
        Allure.step ("Ввести валидные данные + занятый username", ()->{
            Selenide.open(testData.registerPageURL);
            registerPage.setNewUserName(testData.validUsername);
            registerPage.setNewPassword(testData.validPassword);
            registerPage.setNewPasswordConfirmation(testData.validPassword);
            registerPage.setNewEmail(testData.validEmail);
            registerPage.setCheckBox();
            registerPage.clickRegisterButton();
        });
        Allure.step ("Ошибка имеющегося username", ()->{
        registerPage.userNameErrorShows();
        });
    }

    @Test
    @DisplayName("Регистрация нового пользователя + удаление")
    public void registrationNewUserTest(){
    UserBuilder userBuilder = new UserBuilder();
    User newUser = userBuilder.build();
    Allure.step ("Проверить, что имя пользователя не занято", ()-> {
        Assertions.assertEquals(-1, api.getUserID(newUser.getName()));
    });
        try {
            Allure.step("Регистрация нового пользователя", () -> {
            Selenide.open(testData.registerPageURL);
            registerPage.setNewUserName(newUser.getName());
            registerPage.setNewPassword(newUser.getPassword());
            registerPage.setNewPasswordConfirmation(newUser.getPasswordConfirm());
            registerPage.setNewEmail(newUser.getEmail());
            registerPage.setCheckBox();
            registerPage.clickRegisterButton();
            });
            Allure.step("Вход на главную страницу", () -> {
            homePage.shouldBeOpened(newUser.getName());
            });
            }
        finally {
            Allure.step ("Удаление пользователя", () -> {
            Selenide.open(testData.homePageURL);
            Selenide.localStorage().removeItem("orangebrew_token");
            Selenide.open(testData.registerPageURL);
            if (api.getUserID(newUser.getName()) != -1) {
                api.deleteUser(newUser.getName());
            }
            });
                }
    }

    @Test
    @DisplayName("Регистрация отклоняет логин короче трёх символов")
    public void registrationShortUserNameTest(){
        Allure.step("Ввести username короче 3х символов", ()-> {
        Selenide.open(testData.registerPageURL);
        registerPage.setNewUserName(testData.shortUserName);
        registerPage.setNewPassword(testData.validPassword);
        registerPage.setNewPasswordConfirmation(testData.validPassword);
        registerPage.setNewEmail(testData.validEmail);
        registerPage.setCheckBox();
        registerPage.clickRegisterButton();
        });
        Allure.step("Видна ошибка слишком короткого username", () -> {
        registerPage.InvalidUserNameErrorShows();
        });
    }

    @ParameterizedTest
    @DisplayName ("Проверка валидных вариантов userName для регистрации")
    @FieldSource ("listOfValidUserNames")
    public void registrationWithDifferentCredentials(String credentials) {
        userName = credentials;
        User newUser = new UserBuilder().withName(credentials).build();
        registerPage.setNewUserName(credentials);
        registerPage.setNewEmail(newUser.getEmail());
        registerPage.setNewPassword(newUser.getPassword());
        registerPage.setNewPasswordConfirmation(newUser.getPasswordConfirm());
        registerPage.setCheckBox();
        Assertions.assertEquals(-1, api.getUserID(credentials));
        try {
            registerPage.clickRegisterButton();
            homePage.shouldBeOpened(credentials);
        } finally {
            if (api.getUserID(credentials) != -1) {
                api.deleteUser(credentials);
            }
        }
    }

    @ParameterizedTest
    @DisplayName ("Проверка невалидных вариантов userName для регистрации")
    @FieldSource ("listOfInvalidUserNames")
    public void registrationWithInvalidUserNameCredentials(String credentials) {
            userName = credentials;
            User newUser = new UserBuilder().withName(credentials).build();
            uiAuthSteps.openRegistrationAsGuest();
            registerPage.setNewUserName(credentials);
            registerPage.setNewEmail(newUser.getEmail());
            registerPage.setNewPassword(newUser.getPassword());
            registerPage.setNewPasswordConfirmation(newUser.getPasswordConfirm());
            registerPage.setCheckBox();
            Assertions.assertEquals(-1, api.getUserID(credentials));
            try {
                registerPage.clickRegisterButton();
                registerPage.InvalidUserNameErrorShows1();
            }
            finally {
                if (api.getUserID(credentials) != -1) {
                    api.deleteUser(credentials);
                }
            }

        }

    @ParameterizedTest
    @DisplayName ("Проверка коротких вариантов userName для регистрации")
    @FieldSource("listOfShortUserPasswords")
    public void registrationWithTooShortUserNameCredentials(String credentials) {
        userName = credentials;
        User newUser = new UserBuilder().withName(credentials).build();
        uiAuthSteps.openRegistrationAsGuest();
        registerPage.setNewUserName(credentials);
        registerPage.setNewEmail(newUser.getEmail());
        registerPage.setNewPassword(newUser.getPassword());
        registerPage.setNewPasswordConfirmation(newUser.getPasswordConfirm());
        registerPage.setCheckBox();
        Assertions.assertEquals(-1, api.getUserID(credentials));
        try {
            registerPage.clickRegisterButton();
            registerPage.InvalidUserNameErrorShows();
        } finally {
            if (api.getUserID(credentials) != -1) {
                api.deleteUser(credentials);
            }
        }


//    @AfterEach
//    void afterEach() {
//        Api api = new Api();
//        try {
//            api.deleteUser(userName);
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
    }}
