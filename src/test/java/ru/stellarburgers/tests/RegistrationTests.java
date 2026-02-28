package ru.stellarburgers.tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import ru.stellarburgers.api.UserGenerator;
import ru.stellarburgers.api.models.User;
import ru.stellarburgers.pageobjects.LoginPage;
import ru.stellarburgers.pageobjects.MainPage;
import ru.stellarburgers.pageobjects.RegisterPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Регистрация")
public class RegistrationTests extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("Проверка, что после регистрации происходит редирект на страницу входа")
    public void testSuccessfulRegistration() {
        User newUser = UserGenerator.getRandomUser();

        openMainPage();
        LoginPage loginPage = open(BASE_URL, MainPage.class)
                .clickLoginButton()
                .clickRegisterLink()
                .register(newUser.getName(), newUser.getEmail(), newUser.getPassword());

        loginPage.waitForLoginButton();
        assertTrue(loginPage.isLoginButtonDisplayed(), "Не произошёл переход на страницу входа");

        Response loginResponse = userApiClient.loginUser(newUser);
        if (loginResponse.statusCode() == 200) {
            accessToken = userApiClient.getAccessTokenFromResponse(loginResponse);
        } else {
            System.out.println("Не удалось получить токен для удаления пользователя после теста");
        }
    }

    @Test
    @DisplayName("Ошибка для некорректного пароля (менее 6 символов)")
    @Description("Проверка появления сообщения об ошибке при пароле меньше 6 символов")
    public void testRegistrationWithInvalidPassword() {
        User invalidUser = UserGenerator.getUserWithInvalidPassword();

        openMainPage();
        RegisterPage registerPage = open(BASE_URL, MainPage.class)
                .clickLoginButton()
                .clickRegisterLink();

        registerPage.register(invalidUser.getName(), invalidUser.getEmail(), invalidUser.getPassword());

        assertTrue(registerPage.isErrorDisplayed(), "Сообщение об ошибке не отобразилось");
        assertEquals("Некорректный пароль", registerPage.getErrorMessageText());
    }
}