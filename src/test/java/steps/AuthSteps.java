package steps;

import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.RegisterPage;
import utils.UserApiClient;

public class AuthSteps {

    private String email;
    private String password = "123456";

    @Given("unique user is created via API")
    public void createUser() {
        email = UserApiClient.createUser();
    }

    @Given("existing user")
    public void existingUser() {
        email = UserApiClient.createUser();
    }

    @When("user registers in UI")
    public void register() {
        new RegisterPage()
                .open()
                .register(email, password);
    }

    @When("user logs in")
    public void login() {
        new LoginPage()
                .open()
                .login(email, password);
    }

    @Then("user is logged in")
    public void checkLogin() {
        new LoginPage().checkAuthorized();
    }

    @Then("user is authorized")
    public void checkAuth() {
        new LoginPage().checkAuthorized();
    }
}