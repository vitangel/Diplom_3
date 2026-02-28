package ru.stellarburgers.pageobjects;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import static com.codeborne.selenide.Selenide.page;

public class ForgotPasswordPage {

    @FindBy(how = How.XPATH, using = ".//a[@href='/login']")
    private SelenideElement loginLink;

    @Step("Клик по ссылке 'Войти' на странице восстановления пароля")
    public LoginPage clickLoginLink() {
        loginLink.click();
        return page(LoginPage.class);
    }
}