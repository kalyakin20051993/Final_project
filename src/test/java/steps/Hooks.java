package steps;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import static com.codeborne.selenide.Selenide.*;

public class Hooks {

    @Before
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.baseUrl = "https://qa-desk.education-services.ru";
        Configuration.timeout = 10000;
        open("/");
    }

    @After
    public void tearDown() {
        closeWebDriver();
    }
}