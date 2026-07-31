package steps;

import io.cucumber.java.en.*;
import pages.AdsPage;
import pages.LoginPage;
import utils.ScenarioContext;
import utils.TestAd;
import utils.TestData;
import utils.UserApiClient;

public class AdsSteps {

    private final ScenarioContext context;
    private final UserApiClient userApiClient;
    private final LoginPage loginPage;
    private final AdsPage adsPage;

    public AdsSteps(ScenarioContext context, UserApiClient userApiClient) {
        this.context = context;
        this.userApiClient = userApiClient;
        this.loginPage = new LoginPage();
        this.adsPage = new AdsPage();
    }

    @Given("authorized user")
    public void authUser() {
        context.setUser(userApiClient.createUser());
        loginPage.open().login(context.getUser().getEmail(), context.getUser().getPassword());
    }

    @When("user creates ad")
    public void createAd() {
        TestAd ad = new TestAd(0, TestData.adTitle(), TestData.adDescription(), TestData.adPrice());
        context.setAd(ad);
        adsPage.openCreateForm();
        adsPage.createAd(ad);
    }

    @Then("ad is displayed")
    public void checkAd() {
        adsPage.openProfile();
        adsPage.shouldSeeAd(context.getAd().getTitle());
    }

    @Given("user has ad")
    public void userHasAd() {
        context.setUser(userApiClient.createUser());
        loginPage.open().login(context.getUser().getEmail(), context.getUser().getPassword());
        createAd();
        adsPage.openProfile();
        adsPage.shouldSeeAd(context.getAd().getTitle());
    }

    @When("user edits ad")
    public void editAd() {
        String updatedTitle = context.getAd().getTitle() + " updated";
        context.setUpdatedAdTitle(updatedTitle);
        adsPage.openEditForm(context.getAd().getTitle());
        adsPage.editAd(updatedTitle);
        context.getAd().setTitle(updatedTitle);
    }

    @Then("changes are saved")
    public void changesAreSaved() {
        adsPage.openProfile();
        adsPage.shouldSeeAd(context.getUpdatedAdTitle());
    }

    @When("user deletes ad")
    public void deleteAd() {
        adsPage.deleteAd(context.getAd().getTitle());
    }

    @Then("ad disappears")
    public void adDisappears() {
        adsPage.openProfile();
        adsPage.shouldNotSeeAd(context.getAd().getTitle());
    }
}
