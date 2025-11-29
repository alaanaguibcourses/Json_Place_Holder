import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class updatePost implements BASE_URI{
    @Test
    public void updatePost() {

        String requestBody = "{ \"title\":\"updated title\", \"body\":\"updated body\", \"userId\":1 }";

        Response res = given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .put("/posts/1");

        res.then()
                .statusCode(200)
                .body("title", equalTo("updated title"));

        res.prettyPrint();
    }
}
