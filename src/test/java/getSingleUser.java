import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class getSingleUser implements BASE_URI {
    @Test
    public void getSingleUser() {

        Response res = given()
                .baseUri(BASE_URI)
                .accept(ContentType.JSON)
                .when()
                .get("/users/1");

        res.then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("email", notNullValue());

        res.prettyPrint();
    }
}
