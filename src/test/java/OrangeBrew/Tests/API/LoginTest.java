package OrangeBrew.Tests.API;

import OrangeBrew.Data.TestData;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

public class LoginTest {
    TestData testData = new TestData();
    Api setup = new Api();

    @Test
    public void validCredentialsLoginTest(){
        RequestSpecification request = setup.createLoginRequest(testData.validUsername,
                                                                testData.validPassword, testData.loginURI);

        Response response = request.when()
                .post("/api/auth/login")
                .then()
                .statusCode(200)
                .body("user.username", equalTo(testData.validUsername))
                .body("token", not(emptyOrNullString()))
                .extract().response();
        Allure.attachment("Body", response.getBody().asPrettyString());

    }

    @ParameterizedTest(name = "Логин: {0}, неверный пароль: {1}")
    @CsvSource({
            "testUser, wrong-one",
            "unknownUser, wrong-two"
    })
    public void invalidPasswordLoginTest(String username, String invalidPassword){
        TestData testData = new TestData();
        Api setup = new Api();
        RequestSpecification request = setup.createLoginRequest
                (username, invalidPassword, testData.loginURI);
        Response response =
                request.when()
                        .post("/api/auth/login")
                        .then()
                        .extract().response();
        Allure.attachment("Body", response.getBody().asPrettyString());
        response.then()
                .statusCode(401)
                .body("error", equalTo("Invalid credentials"))
                .body("token", emptyOrNullString());
    }


}

