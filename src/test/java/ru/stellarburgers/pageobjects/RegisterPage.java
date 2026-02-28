package ru.stellarburgers.pageobjects;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import static com.codeborne.selenide.Selenide.page;

public class RegisterPage {

    @FindBy(how = How.XPATH, using = ".//label[text()='Имя']/following-sibling::input")
    private SelenideElement nameField;

    @FindBy(how = How.XPATH, using = ".//label[text()='Email']/following-sibling::input")
    private SelenideElement emailField;

    @FindBy(how = How.XPATH, using = ".//label[text()='Пароль']/following-sibling::input")
    private SelenideElement passwordField;

    @FindBy(how = How.XPATH, using = ".//button[text()='Зарегистрироваться']")
    private SelenideElement registerButton;

    @FindBy(how = How.XPATH, using = ".//p[contains(@class, 'input__error')]")
    private SelenideElement errorMessage;

    @FindBy(how = How.XPATH, using = ".//a[@href='/login']")
    private SelenideElement loginLink;

    @Step("Заполнить имя: {name}")
    public void setName(String name) {
        nameField.setValue(name);
    }

    @Step("Заполнить email: {email}")
    public void setEmail(String email) {
        emailField.setValue(email);
    }

    @Step("Заполнить пароль: {password}")
    public void setPassword(String password) {
        passwordField.setValue(password);
    }

    @Step("Клик по кнопке 'Зарегистрироваться'")
    public void clickRegisterButton() {
        registerButton.click();
    }

    @Step("Регистрация пользователя: имя={name}, email={email}, пароль={password}")
    public LoginPage register(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegisterButton();
        return page(LoginPage.class);
    }

    @Step("Получить текст ошибки")
    public String getErrorMessageText() {
        return errorMessage.getText();
    }

    @Step("Проверить, что ошибка отображается")
    public boolean isErrorDisplayed() {
        return errorMessage.isDisplayed();
    }

    @Step("Клик по ссылке 'Войти' на странице регистрации")
    public LoginPage clickLoginLink() {
        loginLink.click();
        return page(LoginPage.class);
    }
}