package ru.stellarburgers.tests;

import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.junit5.AllureJunit5;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.extension.ExtendWith;
import ru.stellarburgers.api.UserApiClient;
import ru.stellarburgers.api.UserGenerator;
import ru.stellarburgers.api.models.User;
import ru.stellarburgers.config.TestConfig;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

@ExtendWith({AllureJunit5.class, TestConfig.class})
public abstract class BaseTest {

    protected static final String BASE_URL = "https://stellarburgers.education-services.ru";
    protected UserApiClient userApiClient = new UserApiClient();
    protected User testUser;
    protected String accessToken;

    protected void createTestUser() {
        testUser = UserGenerator.getRandomUser();
        Response response = userApiClient.createUser(testUser);
        if (response.statusCode() == 200) {
            accessToken = userApiClient.getAccessTokenFromResponse(response);
        } else {
            throw new RuntimeException("Не удалось создать тестового пользователя. Код ответа: " + response.statusCode());
        }
    }

    @AfterEach
    public void cleanUp() {
        if (accessToken != null && !accessToken.isEmpty()) {
            userApiClient.deleteUser(accessToken);
        }
        closeWebDriver();
    }

    protected void openMainPage() {
        open(BASE_URL);
    }
}