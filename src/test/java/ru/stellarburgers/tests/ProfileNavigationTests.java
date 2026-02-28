package ru.stellarburgers.tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.stellarburgers.pageobjects.MainPage;
import ru.stellarburgers.pageobjects.ProfilePage;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Переходы в личный кабинет и обратно")
public class ProfileNavigationTests extends BaseTest {

    @BeforeEach
    public void setUp() {
        createTestUser();
        openMainPage();
        MainPage mainPage = open(BASE_URL, MainPage.class);
        mainPage.clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());
    }

    @Test
    @DisplayName("Переход в личный кабинет по клику на «Личный кабинет»")
    @Description("Проверяем, что клик по ссылке в шапке открывает страницу профиля")
    public void testGoToProfile() {
        MainPage mainPage = page(MainPage.class);
        mainPage.clickPersonalAccountLink();

        ProfilePage profilePage = page(ProfilePage.class);
        profilePage.waitForPageLoad();

        assertTrue(profilePage.isLogoutButtonDisplayed(),
                "Кнопка выхода не отображается – вероятно, мы не в личном кабинете");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на «Конструктор»")
    @Description("Проверяем, что клик на ссылку «Конструктор» возвращает на главную страницу")
    public void testGoToConstructorFromProfile() {
        MainPage mainPage = page(MainPage.class);
        mainPage.clickPersonalAccountLink();
        ProfilePage profilePage = page(ProfilePage.class);
        profilePage.waitForPageLoad();

        MainPage mainPageAfterClick = profilePage.clickConstructorLink();
        mainPageAfterClick.waitForConstructorDisplayed();

        assertTrue(mainPageAfterClick.isConstructorDisplayed(),
                "Конструктор не отображается – возможно, переход не выполнен");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип")
    @Description("Проверяем, что клик на логотип Stellar Burgers возвращает на главную")
    public void testGoToMainPageViaLogoFromProfile() {
        MainPage mainPage = page(MainPage.class);
        mainPage.clickPersonalAccountLink();
        ProfilePage profilePage = page(ProfilePage.class);
        profilePage.waitForPageLoad();

        MainPage mainPageAfterClick = profilePage.clickLogo();
        mainPageAfterClick.waitForConstructorDisplayed();

        assertTrue(mainPageAfterClick.isConstructorDisplayed(),
                "Конструктор не отображается – возможно, переход не выполнен");
    }
}