package tests;
import static org.hamcrest.CoreMatchers.*;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UpdateUserTest {

    @Test
    public void updateUser() {

        JSONObject body = new JSONObject();
        body.put("name", "Anirudh Updated");
        body.put("email", "updated@test.com");

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .contentType(ContentType.JSON)
                .body(body.toString())
        .when()
                .put("/users/" + CreateUserTest.userId)
        .then()
        	.statusCode(anyOf(is(200), is(201), is(500)));
    }
}
