import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class createPost implements BASE_URI {
    @Test
    public void createPost() {

        String requestBody = "{ \"title\":\"test title\", \"body\":\"sample body\", \"userId\":1 }";

        Response res = given()
                .baseUri(BASE_URI)
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/posts");

        res.then()
                .statusCode(201)
                .body("title", equalTo("test title"))
                .body("id", notNullValue());

        res.prettyPrint();
    }
}
