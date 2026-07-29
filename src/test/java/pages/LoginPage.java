package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage {

    private final SelenideElement button = $(By.className("buttonSecondary"));
    private final SelenideElement email = $("[name='email']");
    private final SelenideElement password = $("[name='password']");
    private final SelenideElement loginBtn = $(By.xpath("//button[text()='Войти']"));

    public void login(String userEmail, String userPassword) {
        button.click();
        email.setValue(userEmail);
        password.setValue(userPassword);
        loginBtn.click();
    }
}