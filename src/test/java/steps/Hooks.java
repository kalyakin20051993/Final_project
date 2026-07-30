package steps;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.ScenarioContext;
import utils.UserApiClient;

import static com.codeborne.selenide.Selenide.*;

public class Hooks {

    private final ScenarioContext context;
    private final UserApiClient userApiClient;

    public Hooks(ScenarioContext context, UserApiClient userApiClient) {
        this.context = context;
        this.userApiClient = userApiClient;
    }

    @Before
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.baseUrl = "https://qa-desk.education-services.ru";
        Configuration.timeout = 10000;
        open("/");
        clearBrowserLocalStorage();
    }

    @After
    public void tearDown() {
        userApiClient.deleteAd(context.getUser(), context.getAd());
        closeWebDriver();
    }
}
