package pages;

import utils.TestAd;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class AdsPage extends BasePage {

    public AdsPage openHome() {
        open("/");
        return this;
    }

    public void openCreateForm() {
        button("Разместить объявление").click();
        $x("//h1[normalize-space()='Новое объявление']").shouldBe(visible);
    }

    public void createAd(TestAd ad) {
        $("[name='name']").shouldBe(visible).setValue(ad.getTitle());
        $("textarea[name='description']").shouldBe(visible).setValue(ad.getDescription());
        $("[name='price']").shouldBe(visible).setValue(String.valueOf(ad.getPrice()));
        button("Опубликовать").click();
    }

    public void shouldSeeAd(String title) {
        $("body").shouldHave(text(title));
    }

    public AdsPage openProfile() {
        open("/profile");
        $x("//h1[normalize-space()='Мой профиль']").shouldBe(visible);
        return this;
    }

    public void openEditForm(String currentTitle) {
        openProfile();
        $x("//h2[normalize-space()='" + currentTitle + "']/following::button[1]").shouldBe(visible).click();
        $x("//h1[normalize-space()='Редактировать объявление']").shouldBe(visible);
    }

    public void editAd(String newTitle) {
        $("[name='name']").shouldBe(visible).clear();
        $("[name='name']").setValue(newTitle);
        button("Сохранить изменения").click();
    }

    public void openAdCard(String title) {
        open("/");
        $("[placeholder='Я хочу купить...']").shouldBe(visible).setValue(title);
        button("Применить").click();
        $x("//h2[normalize-space()='" + title + "']").shouldBe(visible).click();
        $x("//h1[normalize-space()='" + title + "']").shouldBe(visible);
    }

    public void deleteAd(String title) {
        openAdCard(title);
        button("Удалить").click();
    }

    public void shouldNotSeeAd(String title) {
        $("body").shouldNotHave(text(title));
    }
}
