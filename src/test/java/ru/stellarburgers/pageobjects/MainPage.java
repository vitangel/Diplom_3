package ru.stellarburgers.pageobjects;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

public class MainPage {

    @FindBy(how = How.XPATH, using = ".//button[text()='Войти в аккаунт']")
    private SelenideElement loginButton;

    @FindBy(how = How.XPATH, using = ".//a[@href='/account']")
    private SelenideElement personalAccountLink;

    @FindBy(how = How.XPATH, using = ".//span[text()='Булки']/parent::div")
    private SelenideElement bunsTab;

    @FindBy(how = How.XPATH, using = ".//span[text()='Соусы']/parent::div")
    private SelenideElement saucesTab;

    @FindBy(how = How.XPATH, using = ".//span[text()='Начинки']/parent::div")
    private SelenideElement fillingsTab;

    @FindBy(how = How.XPATH, using = ".//div[contains(@class, 'tab_tab_type_current')]//span")
    private SelenideElement activeTab;

    @FindBy(how = How.XPATH, using = ".//a[@href='/']")
    private SelenideElement constructorLink;

    @FindBy(how = How.XPATH, using = ".//div[@class='AppHeader_header__logo__2D0X2']/a")
    private SelenideElement logo;

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public LoginPage clickLoginButton() {
        loginButton.click();
        return page(LoginPage.class);
    }

    @Step("Клик по ссылке 'Личный кабинет'")
    public void clickPersonalAccountLink() {
        personalAccountLink.click();
    }

    @Step("Клик по разделу 'Булки'")
    public void clickBunsTab() {
        bunsTab.click();
    }

    @Step("Клик по разделу 'Соусы'")
    public void clickSaucesTab() {
        saucesTab.click();
    }

    @Step("Клик по разделу 'Начинки'")
    public void clickFillingsTab() {
        fillingsTab.click();
    }

    @Step("Получить текст активного таба")
    public String getActiveTabText() {
        activeTab.shouldBe(visible);
        return activeTab.getText();
    }

    @Step("Клик по логотипу Stellar Burgers")
    public MainPage clickLogo() {
        logo.click();
        return this;
    }

    @Step("Клик по ссылке 'Конструктор'")
    public MainPage clickConstructorLink() {
        constructorLink.click();
        return this;
    }

    @Step("Проверить, отображается ли конструктор (например, таб 'Булки')")
    public boolean isConstructorDisplayed() {
        return bunsTab.isDisplayed();
    }

    @Step("Проверить, отображается ли кнопка 'Войти в аккаунт'")
    public boolean isLoginButtonDisplayed() {
        return loginButton.isDisplayed();
    }

    @Step("Проверить, авторизован ли пользователь (кнопка 'Войти в аккаунт' не видна)")
    public boolean isUserAuthorized() {
        return !loginButton.isDisplayed();
    }

    @Step("Ожидание отображения конструктора")
    public void waitForConstructorDisplayed() {
        bunsTab.shouldBe(visible, Duration.ofSeconds(10));
    }
}