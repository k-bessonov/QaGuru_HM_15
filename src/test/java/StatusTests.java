import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasKey;
import static org.hamcrest.Matchers.is;

public class StatusTests {

    @Test
    @DisplayName("Проверка значения total без вывода логов")
    void checkTotal50() {
        get("https://selenoid.autotests.cloud/status")
                .then()
                .body("total", is(50));
    }

    @Test
    @DisplayName("Проверка значения total с полным выводом логов")
    void checkTotalWithResponseLogs() {
        get("https://selenoid.autotests.cloud/status")
                .then()
                .log().all()
                .body("total", is(5));
    }

    @Test
    @DisplayName("Проверка значения total с полным выводом логов")
    void checkTotalWithLogs() {
        given()
                .log().all()
                .get("https://selenoid.autotests.cloud/status")
                .then()
                .log().all()
                .body("total", is(5));
    }

    @Test
    @DisplayName("Проверка значения total с выводом логов для uri и body")
    void checkTotalWithSomeLogs() {
        given()
                .log().uri()
                .get("https://selenoid.autotests.cloud/status")
                .then()
                .log().body()
                .body("total", is(5));
    }

    @Test
    @DisplayName("Проверка значения статус-кода, total и дополнительных атрибутов")
    void checkTotalWithStatusLogs() {
        given()
                .log().uri()
                .get("https://selenoid.autotests.cloud/status")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("total", is(5))
                .body("browsers.chrome", hasKey("127.0"))
                .body("browsers.firefox", hasKey("124.0"));
    }
}
