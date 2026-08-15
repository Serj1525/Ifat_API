package validator;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import constants.ApiConfig; // Импортируем наши константы

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasKey;

public class RateValidator {

    @Step("Проверить, что статус код равен {1} и JSON-схема валидна")
    public void validateSchema(Response response, int statusCode) {
        response.then()
                .log().all()
                .statusCode(statusCode)
                .body(matchesJsonSchemaInClasspath(ApiConfig.RATE_SCHEMA_PATH)); // Юзаем константу
    }

    @Step("Проверить заголовок Content-Type на наличие application/json")
    public void validateHeader(Response response) {
        response.then()
                .header("Content-Type", containsString("application/json"));
    }

    @Step("Проверить наличие обязательных ключей в теле ответа")
    public void validateKeys(Response response) {
        response.then()
                .body("$", hasKey("amount"))
                .body("$", hasKey("grow"))
                .body("$", hasKey("delta"))
                .body("$", hasKey("scale"));
    }
}
