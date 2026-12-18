package OrangeBrew.Tests.API;

import OrangeBrew.Builders.RecipeBuilder;
import OrangeBrew.Builders.RecipeRequestBuilder;
import OrangeBrew.Data.RecipeRequest;
import OrangeBrew.Data.TestData;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;

public class RecipesTest {

    @Test
    public void basicRecipeCreatingTest() {
        RecipeBuilder builder = new RecipeBuilder();
        RecipeRequest recipeRequest = builder.build();
        Api api = new Api();
        TestData testData = new TestData();
        RequestSpecification request = api.
                createLoginRequest(testData.validUsername, testData.validPassword, testData.loginURI);
        String token = request.when()
                .post("/api/auth/login")
                .then()
                .statusCode(200)
                .body("user.username", equalTo(testData.validUsername))
                .extract()
                .path("token");
        Response response = RestAssured.given()
                .when()
                .baseUri(testData.loginURI)
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(recipeRequest)
                .post("/api/recipes");

        int recipeId = ((Number) response.path("id")).intValue();

        try {
            response.then()
                    .statusCode(201)
                    .body("name", equalTo(recipeRequest.name));
        } finally {
            RestAssured.given()
                    .when()
                    .baseUri(testData.loginURI)
                    .header("Authorization", "Bearer " + token)
                    .delete("/api/recipes/" + recipeId)
                    .then()
                    .statusCode(200)
                    .body("ok", equalTo(true));
            RestAssured.given()
                    .when()
                    .baseUri(testData.loginURI)
                    .header("Authorization", "Bearer " + token)
                    .get("/api/recipes/" + recipeId)
                    .then()
                    .statusCode(404);


        }
    }


    @Test
    public void fullRecipeCreationTest() {
        RecipeRequest recipeRequest = new RecipeRequestBuilder().build();
        Api api = new Api();
        TestData testData = new TestData();
        RequestSpecification request = api.
                createLoginRequest(testData.validUsername, testData.validPassword, testData.loginURI);
        String token = request.when()
                .post("/api/auth/login")
                .then()
                .statusCode(200)
                .body("user.username", equalTo(testData.validUsername))
                .extract()
                .path("token");
        Response response = RestAssured.given()
                .when()
                .baseUri(testData.loginURI)
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(recipeRequest)
                .post("/api/recipes");

        int recipeId = ((Number) response.path("id")).intValue();

        try {
            response.then()
                    .statusCode(201)
                    .body("name", equalTo(recipeRequest.name));

            Response getResponse = RestAssured.given()
                    .when()
                    .baseUri(testData.loginURI)
                    .header("Authorization", "Brearer " + token)
                    .get("/api/recipes/" + recipeId)
                    .then()
                    .statusCode(200)
                    .extract()
                    .response();
            RecipeRequest savedRecipe = getResponse.as(RecipeRequest.class);
            System.out.println(savedRecipe);
        }
        finally
        {
            RestAssured.given()
                    .when()
                    .baseUri(testData.loginURI)
                    .header("Authorization", "Bearer " + token)
                    .delete("/api/recipes/" + recipeId)
                    .then()
                    .statusCode(200)
                    .body("ok", equalTo(true));
            RestAssured.given()
                    .when()
                    .baseUri(testData.loginURI)
                    .header("Authorization", "Bearer " + token)
                    .get("/api/recipes/" + recipeId)
                    .then()
                    .statusCode(404);


        }
    }

}



