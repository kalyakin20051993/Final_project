package steps;

import io.cucumber.java.en.*;
import pages.AdsPage;
import pages.RegisterPage;
import utils.UserApiClient;

public class AdsSteps {

    AdsPage adsPage = new AdsPage();

    private String email;
    private String existingEmail;
    private final String password = "123456";

    @Given("authorized user")
    public void authUser() {
        adsPage.open();
    }

    @When("user creates ad")
    public void createAd() {
        adsPage.createAd("Test title", "Test description");
    }

    @Then("ad is displayed")
    public void checkAd() {
        adsPage.shouldSeeAd("Test title");
    }

    @When("user edits ad")
    public void editAd() {
        adsPage.editAd("Updated title");
    }

    @Then("ad is updated")
    public void checkUpdated() {
        adsPage.shouldSeeAd("Updated title");
    }

    @When("user deletes ad")
    public void deleteAd() {
        adsPage.deleteAd();
    }

    @Then("ad is removed")
    public void checkDeleted() {
        adsPage.shouldNotSeeAd();
    }

    @Given("existing user")
    public void existingUser() {
        email = UserApiClient.createUser();
        existingEmail = email;
    }

    @When("user tries to register again")
    public void userTriesToRegisterAgain() {
        new RegisterPage()
                .open()
                .register(existingEmail, "123456");
    }

    @Then("error message is shown")
    public void errorMessageIsShown() {
        new RegisterPage()
                .checkError("User already exists");
    }

    @Given("user has ad")
    public void userHasAd() {
        String token = UserApiClient.loginAndGetToken();

        UserApiClient.createAd(token, "Auto ad", "desc");
    }

    @Then("changes are saved")
    public void changesAreSaved() {
        new AdsPage().shouldSeeAd("Updated title");
    }

    @Then("ad disappears")
    public void adDisappears() {
        new AdsPage().shouldNotSeeAd();
    }
}