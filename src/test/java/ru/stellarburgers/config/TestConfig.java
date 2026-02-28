package ru.stellarburgers.config;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class TestConfig implements BeforeAllCallback {

    private static final String CHROME = "chrome";
    private static final String YANDEX = "yandex";

    @Override
    public void beforeAll(ExtensionContext context) {
        String browser = System.getProperty("browser", CHROME).toLowerCase();
        configureBrowser(browser);
        Configuration.timeout = 10000;
        Configuration.browserSize = "1920x1080";
        Configuration.headless = false;
        Configuration.screenshots = true;
        Configuration.savePageSource = false;
    }

    private void configureBrowser(String browser) {
        switch (browser) {
            case YANDEX:
                Configuration.browser = CHROME;
                String yandexPath = getYandexBinaryPath();
                if (yandexPath != null) {
                    Configuration.browserBinary = yandexPath;
                } else {
                    throw new RuntimeException(
                            "Яндекс.Браузер не найден."
                    );
                }
                break;
            case CHROME:
            default:
                Configuration.browser = CHROME;
                break;
        }
    }

    private String getYandexBinaryPath() {
        String path = System.getProperty("yandex.browser.path");
        if (path != null && !path.isEmpty()) {
            return path;
        }

        String osName = System.getProperty("os.name").toLowerCase();

        if (osName.contains("linux")) {
            String[] commonPaths = {
                    "/usr/bin/yandex-browser",
                    "/usr/local/bin/yandex-browser",
                    "/opt/yandex/browser"
            };
            for (String p : commonPaths) {
                if (new java.io.File(p).exists()) {
                    return p;
                }
            }
        } else if (osName.contains("win")) {
            String userHome = System.getProperty("user.home");
            String[] commonPaths = {
                    userHome + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe",
                    "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe",
                    "C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe"
            };
            for (String p : commonPaths) {
                if (new java.io.File(p).exists()) {
                    return p;
                }
            }
        } else if (osName.contains("mac")) {
            String[] commonPaths = {
                    "/Applications/Yandex.app/Contents/MacOS/Yandex",
                    "/Applications/Yandex Browser.app/Contents/MacOS/Yandex Browser"
            };
            for (String p : commonPaths) {
                if (new java.io.File(p).exists()) {
                    return p;
                }
            }
        }
        return null;
    }
}