import enums.Currency;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import validator.RateSteps;
import validator.RateValidator;

public class OnlinerTest {
    private final RateSteps steps = new RateSteps();
    private final RateValidator validator = new RateValidator();

    @DataProvider(name = "currencies")
    public Object[][] currency() {
        return new Object[][]{
                {Currency.RUB.getCode()},
                {Currency.EUR.getCode()},
                {Currency.USD.getCode()},
        };
    }

    @Test(dataProvider = "currencies", description = "Валидация API курсов валют Onliner")
    @TmsLink("Onliner")
    @Issue("Onliner")
    @Description("Валидация API курсов валют Onliner")
    @Severity(SeverityLevel.BLOCKER)
    public void checkRates(String currency) {
        Response response = steps.getResponse(currency);
        validator.validateSchema(response, 200);
        validator.validateHeader(response);
        validator.validateKeys(response);
    }
}
