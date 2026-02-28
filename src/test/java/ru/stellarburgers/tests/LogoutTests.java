package ru.stellarburgers.tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.stellarburgers.pageobjects.MainPage;
import ru.stellarburgers.pageobjects.ProfilePage;
import ru.stellarburgers.pageobjects.LoginPage;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Выход из аккаунта")
public class LogoutTests extends BaseTest {

    @BeforeEach
    public void setUp() {
        createTestUser();
        openMainPage();
        MainPage mainPage = open(BASE_URL, MainPage.class);
        mainPage.clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());
    }

    @Test
    @DisplayName("Выход по кнопке «Выйти» в личном кабинете")
    @Description("Проверка, что после клика на кнопку выхода пользователь выходит из системы")
    public void testLogout() {
        MainPage mainPage = page(MainPage.class);
        mainPage.clickPersonalAccountLink();
        ProfilePage profilePage = page(ProfilePage.class);

        profilePage.clickLogoutButton();

        LoginPage loginPage = page(LoginPage.class);
        loginPage.getLoginButton().shouldBe(visible, Duration.ofSeconds(10));
        assertTrue(loginPage.isLoginButtonDisplayed(),
                "Кнопка 'Войти' не отображается на странице входа после выхода");
    }
}