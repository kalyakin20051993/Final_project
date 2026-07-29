package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class AdsPage {

    private SelenideElement createBtn = $("button.create");
    private SelenideElement titleInput = $("input[name='title']");
    private SelenideElement descInput = $("textarea[name='description']");

    public void createAd(String title, String desc) {
        createBtn.click();
        titleInput.setValue(title);
        descInput.setValue(desc);
        $("button.submit").click();
    }

    public void shouldSeeAd(String title) {
        $("body").shouldHave(text(title));
    }

    public void editAd(String newTitle) {
        $("button.edit").click();
        titleInput.setValue(newTitle);
        $("button.save").click();
    }

    public void deleteAd() {
        $("button.delete").click();
    }

    public void shouldNotSeeAd() {
        $("body").shouldNotHave(text("Test title"));
    }
}