import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class getSingleUserNotFound implements BASE_URI{
    @Test
    public void getSingleUserNotFound() {

        Response res = given()
                .baseUri(BASE_URI)
                .accept(ContentType.JSON)
                .when()
                .get("/users/9999"); // مش موجود

        // ممكن تعدل statusCode لو API يرجع 404
        res.then()
                .statusCode(200);

        res.prettyPrint();
    }
}
