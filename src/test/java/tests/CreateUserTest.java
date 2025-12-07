package tests;

import org.json.JSONObject;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserTest {

    public static int userId; // <-- IMPORTANT

    @Test
    public void createUser() {

        JSONObject body = new JSONObject();
        body.put("name", "Anirudh");
        body.put("username", "anirudhQA");
        body.put("email", "anirudh@test.com");

        Response response =
                given()
                    .baseUri("https://jsonplaceholder.typicode.com")
                    .contentType(ContentType.JSON)
                    .body(body.toString())
                .when()
                    .post("/users")
                .then()
                    .statusCode(anyOf(is(201), is(200)))
                    .extract()
                    .response();

        userId = response.jsonPath().getInt("id");
        System.out.println("User ID Created = " + userId);
    }
}
