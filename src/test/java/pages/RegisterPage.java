package pages;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class RegisterPage extends BasePage {

    public RegisterPage open() {
        open("/");
        button("Вход и регистрация").click();
        button("Нет аккаунта").click();
        return this;
    }

    public void register(String email, String password) {
        $("[name='email']").shouldBe(visible).setValue(email);
        $("[name='password']").shouldBe(visible).setValue(password);
        $("[name='submitPassword']").shouldBe(visible).setValue(password);
        button("Создать аккаунт").click();
    }

    public void shouldShowError() {
        $x("//*[normalize-space()='Ошибка']").shouldBe(visible);
    }

    public void shouldBeAuthorized() {
        button("Выйти").shouldBe(visible);
        $("h3").shouldHave(text("User"));
    }
}
