package ru.stellarburgers.pageobjects;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

public class ProfilePage {

    @FindBy(how = How.XPATH, using = "//button[contains(@class, 'Account_button__') and text()='Выход']")
    private SelenideElement logoutButton;

    @FindBy(how = How.XPATH, using = ".//a[@href='/']")
    private SelenideElement constructorLink;

    @FindBy(how = How.XPATH, using = ".//div[@class='AppHeader_header__logo__2D0X2']/a")
    private SelenideElement logo;

    @Step("Ожидание загрузки страницы профиля")
    public void waitForPageLoad() {
        logoutButton.shouldBe(visible, Duration.ofSeconds(10));
    }

    @Step("Клик по кнопке 'Выход'")
    public void clickLogoutButton() {
        logoutButton.click();
    }

    @Step("Клик по ссылке 'Конструктор'")
    public MainPage clickConstructorLink() {
        constructorLink.click();
        return page(MainPage.class);
    }

    @Step("Клик по логотипу Stellar Burgers")
    public MainPage clickLogo() {
        logo.click();
        return page(MainPage.class);
    }

    @Step("Проверить отображение кнопки 'Выход'")
    public boolean isLogoutButtonDisplayed() {
        return logoutButton.isDisplayed();
    }
}