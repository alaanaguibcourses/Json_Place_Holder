import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class deletePost implements BASE_URI {
    @Test
    public void deletePost() {

        Response res = given()
                .baseUri(BASE_URI)
                .accept(ContentType.JSON)
                .when()
                .delete("/posts/1");

        res.then()
                .statusCode(200);

        res.prettyPrint();
    }
}
