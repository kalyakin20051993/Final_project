package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage {

    private final SelenideElement email = $("[name='email']");
    private final SelenideElement password = $("[name='password']");

    public LoginPage open() {
        open("/");
        button("Вход и регистрация").click();
        return this;
    }

    public void login(String userEmail, String userPassword) {
        email.shouldBe(visible).setValue(userEmail);
        password.shouldBe(visible).setValue(userPassword);
        button("Войти").click();
    }

    public void shouldBeAuthorized() {
        button("Выйти").shouldBe(visible);
        $("h3").shouldHave(text("User"));
    }
}
