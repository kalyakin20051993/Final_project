package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class BasePage {
    protected void open(String path) {
        Selenide.open(path);
    }

    protected SelenideElement button(String text) {
        return $x("//button[normalize-space()='" + text + "']").shouldBe(visible);
    }
}
