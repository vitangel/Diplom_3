package ru.stellarburgers.pageobjects;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import java.time.Duration;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

public class LoginPage {

    @FindBy(how = How.XPATH, using = ".//label[text()='Email']/following-sibling::input")
    private SelenideElement emailField;

    @FindBy(how = How.XPATH, using = ".//label[text()='Пароль']/following-sibling::input")
    private SelenideElement passwordField;

    @FindBy(how = How.XPATH, using = "//button[text()='Войти']")
    private SelenideElement loginButton;

    @FindBy(how = How.XPATH, using = ".//a[@href='/register']")
    private SelenideElement registerLink;

    @FindBy(how = How.XPATH, using = ".//a[@href='/forgot-password']")
    private SelenideElement forgotPasswordLink;

    @Step("Заполнить поле Email: {email}")
    public void setEmail(String email) {
        emailField.setValue(email);
    }

    @Step("Заполнить поле Пароль: {password}")
    public void setPassword(String password) {
        passwordField.setValue(password);
    }

    @Step("Клик по кнопке 'Войти'")
    public MainPage clickLoginButton() {
        loginButton.click();
        return page(MainPage.class);
    }

    @Step("Выполнить вход с email: {email} и паролем: {password}")
    public MainPage login(String email, String password) {
        setEmail(email);
        setPassword(password);
        return clickLoginButton();
    }

    @Step("Клик по ссылке 'Зарегистрироваться'")
    public RegisterPage clickRegisterLink() {
        registerLink.click();
        return page(RegisterPage.class);
    }

    @Step("Клик по ссылке 'Восстановить пароль'")
    public ForgotPasswordPage clickForgotPasswordLink() {
        forgotPasswordLink.click();
        return page(ForgotPasswordPage.class);
    }

    @Step("Проверить, отображается ли кнопка 'Войти'")
    public boolean isLoginButtonDisplayed() {
        return loginButton.isDisplayed();
    }

    @Step("Ожидание появления кнопки 'Войти'")
    public void waitForLoginButton() {
        loginButton.shouldBe(visible, Duration.ofSeconds(10));
    }

    public SelenideElement getLoginButton() {
        return loginButton;
    }
}