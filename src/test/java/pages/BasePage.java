package pages;

import com.codeborne.selenide.Selenide;

public class BasePage {
    public void open(String path) {
        Selenide.open(path);
    }
}