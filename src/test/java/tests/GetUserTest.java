package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class GetUserTest {

    @Test
    public void getUser() {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
        .when()
                .get("/users/" + CreateUserTest.userId)
        .then()
                .statusCode(anyOf(is(200), is(404)));   
    }
}