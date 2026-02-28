package ru.stellarburgers.tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.stellarburgers.pageobjects.*;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Вход в систему")
public class LoginTests extends BaseTest {

    @BeforeEach
    public void setUp() {
        createTestUser();
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    @Description("Проверка входа через главную страницу")
    public void testLoginViaMainPageLoginButton() {
        openMainPage();
        MainPage mainPage = open(BASE_URL, MainPage.class);
        mainPage.clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isUserAuthorized(), "Пользователь не авторизован");
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Description("Проверка входа через личный кабинет")
    public void testLoginViaPersonalAccountLink() {
        openMainPage();
        MainPage mainPage = open(BASE_URL, MainPage.class);
        mainPage.clickPersonalAccountLink();
        LoginPage loginPage = page(LoginPage.class);
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        mainPage = page(MainPage.class);
        assertTrue(mainPage.isUserAuthorized(), "Пользователь не авторизован");
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка входа через ссылку «Войти» на странице регистрации")
    public void testLoginViaRegisterForm() {
        openMainPage();
        LoginPage loginPageFromMain = open(BASE_URL, MainPage.class)
                .clickLoginButton();

        RegisterPage registerPage = loginPageFromMain.clickRegisterLink();
        LoginPage loginPage = registerPage.clickLoginLink();

        loginPage.login(testUser.getEmail(), testUser.getPassword());

        MainPage mainPage = page(MainPage.class);
        assertTrue(mainPage.isUserAuthorized(), "Пользователь не авторизован");
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка входа через ссылку «Войти» на странице восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        openMainPage();
        LoginPage loginPageFromMain = open(BASE_URL, MainPage.class)
                .clickLoginButton();

        ForgotPasswordPage forgotPasswordPage = loginPageFromMain.clickForgotPasswordLink();
        LoginPage loginPage = forgotPasswordPage.clickLoginLink();

        loginPage.login(testUser.getEmail(), testUser.getPassword());

        MainPage mainPage = page(MainPage.class);
        assertTrue(mainPage.isUserAuthorized(), "Пользователь не авторизован");
    }
}