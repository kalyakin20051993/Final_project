package pages;

import com.codeborne.selenide.Selenide;
import pages.BasePage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class RegisterPage extends BasePage {

    public RegisterPage open() {
        Selenide.open("/register");
        return this;
    }

    public void register(String email, String password) {
        $("[name='email']").setValue(email);
        $("[name='password']").setValue(password);
        $("[name='submit Password']").setValue(password);
        $("button[type='submit']").click();
    }

    public void checkError(String text) {
        $(".error-message").shouldHave(text(text));
    }
}