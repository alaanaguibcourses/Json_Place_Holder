import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

public class getAllUsers implements BASE_URI {
    @Test
    public void getAllUsers() {

        Response res = given()
                .baseUri(BASE_URI)
                .accept(ContentType.JSON)
                .when()
                .get("/users");

        res.then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue());

        res.prettyPrint();
    }
}
