package tests;

import static org.hamcrest.Matchers.anyOf;
import org.testng.annotations.Test;
import static org.hamcrest.CoreMatchers.*;
import static io.restassured.RestAssured.given;

public class DeleteUserTest {

    @Test
    public void deleteUser() {

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
        .when()
                .delete("/users/" + CreateUserTest.userId)
        .then()
                .statusCode(anyOf(is(200), is(204)));
    }
}
