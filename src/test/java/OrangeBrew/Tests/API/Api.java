package OrangeBrew.Tests.API;

import OrangeBrew.Data.TestData;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Assertions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.hamcrest.Matchers.*;

public class Api {
TestData testData = new TestData();

    public RequestSpecification createLoginRequest(String username, String password, String uri) {
        Map<String, String> credentials =  new HashMap<>();
        credentials.put("username", username);
        credentials.put("password", password);
        RequestSpecification request = RestAssured.given();
        request.baseUri(uri);
        request.contentType("application/json");
        request.body(credentials);
        return request;
    }
    public String getAdminToken(){
        Api setup = new Api();
        RequestSpecification request = setup.createLoginRequest("admin",
                "admin123", testData.loginURI);
        String adminToken = request.when()
                .post("/api/auth/login")
                .then()
                .statusCode(200)
                .body("user.username", equalTo("admin"))
                .body("user.role", equalTo("admin"))
                .body("token", not(emptyOrNullString()))
                .extract()
                .path("token");
        return adminToken;

    }
    public int getUserID(String userName){
        Api setup = new Api();
        String adminToken = setup.getAdminToken();
        Response response = RestAssured .given()
                .baseUri(testData.loginURI)
                .header("Authorization", "Bearer " + adminToken)
                .when()
                .get("/api/users")
                .then()
                .statusCode(200)
                .extract()
                .response();

        List<Map<String, Object>> users = response.jsonPath().getList("$");
        int userID = users.stream().filter (i -> i.get("username").equals(userName))
                .map (i -> ((Number) i.get("id")).intValue())
                .findFirst()
                .orElse(-1);
        return userID;
    }
    public int getUserID(String userName, String token){
                Response response = RestAssured .given()
                .baseUri(testData.loginURI)
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/users")
                .then()
                .statusCode(200)
                .extract()
                .response();

        List<Map<String, Object>> users = response.jsonPath().getList("$");
        int userID = users.stream().filter (i -> i.get("username").equals(userName))
                .map (i -> ((Number) i.get("id")).intValue())
                .findFirst()
                .orElse(-1);
        return userID;
    }
    public void deleteUser(String userName){
        String adminToken = getAdminToken();
        int userId = getUserID(userName,  adminToken);
        Assertions.assertNotEquals(-1, userId,
                    "Пользователь не найден: " + userName);
        Response response = RestAssured.given()
                .baseUri(testData.loginURI)
                .header("Authorization", "Bearer " + adminToken)
                .when()
                .delete("/api/users/" + userId)
                .then()
                .statusCode(200)
                .extract()
                .response();
        response.prettyPrint();

        RestAssured.given().baseUri(testData.loginURI)
                .header("Authorization", "Bearer " + adminToken)
                .when()
                .get("/api/admin/users/" + userId)
                .then()
                .statusCode(404);
    }
    public Map<String, Integer> getAllUsers(){
        Api setup = new Api();
        String adminToken = getAdminToken();
        Response response = RestAssured.given()
                .baseUri(testData.loginURI)
                .contentType("application/json")
                .header("Authorization", "Bearer " + adminToken)
                .when()
                .get("/api/users")
                .then()
                .statusCode(200)
                .extract()
                .response();
        List<Map<String, Object>> users = response.jsonPath().getList("$");
        Map<String, Integer> userIDs = new HashMap<>();
        users.stream().forEach(i -> {
            userIDs.put(i.get("username").toString(), ((Number) i.get("id")).intValue());

        });
        return userIDs;

    }
    public void deleteAllUsersExceptAdminAndTestUser(){
        String adminToken = getAdminToken();
        Map<String, Integer>  userIDs = getAllUsers();
        List <Integer> list = userIDs.entrySet().stream()
                .filter(i -> !i.getKey().equals("admin") && !i.getKey().equals("testUser"))
                .map(i -> i.getValue()).collect(Collectors.toList());
        for (Integer i : list) {
            RestAssured.given()
                    .baseUri(testData.loginURI)
                    .header("Authorization", "Bearer " + adminToken)
                    .when()
                    .delete("/api/users/" + i)
                    .then()
                    .statusCode(200);
        }
    }

    static void main() {
       Api api = new Api();

    }
}
