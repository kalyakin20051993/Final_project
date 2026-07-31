package steps;

import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.RegisterPage;
import utils.ScenarioContext;
import utils.TestData;
import utils.TestUser;
import utils.UserApiClient;

public class AuthSteps {

    private final ScenarioContext context;
    private final UserApiClient userApiClient;
    private final RegisterPage registerPage;
    private final LoginPage loginPage;

    public AuthSteps(ScenarioContext context, UserApiClient userApiClient) {
        this.context = context;
        this.userApiClient = userApiClient;
        this.registerPage = new RegisterPage();
        this.loginPage = new LoginPage();
    }

    @Given("a visitor with unique registration data")
    public void visitorWithUniqueRegistrationData() {
        context.setUser(new TestUser(0, TestData.email(), TestData.password(), null));
    }

    @Given("an existing user created via API")
    public void existingUserCreatedViaApi() {
        context.setUser(userApiClient.createUser());
    }

    @When("user registers in UI")
    public void register() {
        registerPage.open().register(context.getUser().getEmail(), context.getUser().getPassword());
    }

    @When("user tries to register again")
    public void userTriesToRegisterAgain() {
        registerPage.open().register(context.getUser().getEmail(), context.getUser().getPassword());
    }

    @When("user logs in")
    public void login() {
        loginPage.open().login(context.getUser().getEmail(), context.getUser().getPassword());
    }

    @Then("user is logged in")
    public void checkLogin() {
        registerPage.shouldBeAuthorized();
    }

    @Then("user is authorized")
    public void checkAuth() {
        loginPage.shouldBeAuthorized();
    }

    @Then("duplicate registration error is shown")
    public void duplicateRegistrationErrorIsShown() {
        registerPage.shouldShowError();
    }
}
