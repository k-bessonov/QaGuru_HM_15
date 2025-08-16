import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.is;

public class ReqresTests extends TestBase {

    @Test
    @DisplayName("Проверка значения email по запросу GET <<SINGLE USER>>")
    void successfulSingleUserTest() {

        given()
                .header("x-api-key", apiKey)
                .log().uri()
                .when()
                .get("/users/2")

                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("data.email", is("janet.weaver@reqres.in"));
    }

    @Test
    @DisplayName("Проверка значения name по запросу POST <<CREATE>>")
    void successfulCreateTest() {
        String authData = "{\"name\": \"morpheus\", \"job\": \"leader\"}";

        given()
                .body(authData)
                .contentType(JSON)
                .log().uri()
                .header("x-api-key", apiKey)

                .when()
                .post("/users")

                .then()
                .log().status()
                .log().body()
                .statusCode(201)
                .body("name", is("morpheus"));
    }

    @Test
    @DisplayName("Проверка значения job по запросу PUT <<UPDATE>>")
    void successfulUpdateTest() {
        String authData = "{\"name\": \"morpheus\", \"job\": \"zion resident\"}";

        given()
                .body(authData)
                .contentType(JSON)
                .log().uri()
                .header("x-api-key", apiKey)

                .when()
                .put("/users/2")

                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("job", is("zion resident"));
    }

    @Test
    @DisplayName("Проверка значения token по запросу POST <<REGISTER>>")
    void successfulRegisterTest() {
        String authData = "{\"email\": \"eve.holt@reqres.in\", \"password\": \"pistol\"}";

        given()
                .body(authData)
                .contentType(JSON)
                .log().uri()
                .header("x-api-key", apiKey)

                .when()
                .post("/register")

                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("token", is("QpwL5tke4Pnpja7X4"));
    }

    @Test
    @DisplayName("Проверка выполнения запроса DELETE")
    void unsuccessfulRegisterTest() {

        given()
                .header("x-api-key", apiKey)
                .log().uri()
                .when()

                .delete("/users/2")

                .then()
                .log().status()
                .statusCode(204);
    }

}
