package validator;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasKey;

import constants.ApiConfig;
import io.qameta.allure.Step;
import io.restassured.response.Response;

public class RateSteps {
    @Step("Отправить GET запрос курса для валюты: {0}")
    public Response getResponse(String currency) {
        return given()
                .log().all()
                .queryParam("currency", currency)
                .queryParam("type", "nbrb")
                .when()
                .get(ApiConfig.BASE_URL)
                .then().log().all()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"))
                .body("$", hasKey("amount"))
                .body("$", hasKey("grow"))
                .body("$", hasKey("scale"))
                .extract()
                .response();
    }
}
