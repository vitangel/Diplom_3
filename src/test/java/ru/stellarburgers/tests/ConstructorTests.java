package ru.stellarburgers.tests;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.stellarburgers.pageobjects.MainPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Конструктор")
public class ConstructorTests extends BaseTest {

    @Test
    @DisplayName("Переход к разделу «Булки»")
    @Description("Проверка, что клик по табу «Булки» делает его активным")
    public void testBunsTab() {
        openMainPage();
        MainPage mainPage = open(BASE_URL, MainPage.class);
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();
        Selenide.sleep(500);
        String activeTabText = mainPage.getActiveTabText();
        assertEquals("Булки", activeTabText, "Активный таб не 'Булки'");
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    @Description("Проверка, что клик по табу «Соусы» делает его активным")
    public void testSaucesTab() {
        openMainPage();
        MainPage mainPage = open(BASE_URL, MainPage.class);
        mainPage.clickSaucesTab();
        assertEquals("Соусы", mainPage.getActiveTabText(), "Активный таб не 'Соусы'");
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Description("Проверка, что клик по табу «Начинки» делает его активным")
    public void testFillingsTab() {
        openMainPage();
        MainPage mainPage = open(BASE_URL, MainPage.class);
        mainPage.clickFillingsTab();
        assertEquals("Начинки", mainPage.getActiveTabText(), "Активный таб не 'Начинки'");
    }
}