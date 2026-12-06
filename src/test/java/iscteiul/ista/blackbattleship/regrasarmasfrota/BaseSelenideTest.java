package iscteiul.ista.blackbattleship.regrasarmasfrota;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Configuração comum da test suite Selenide (browser, tempos de espera e integração com o Allure).
 *
 * @author 122615
 */
public abstract class BaseSelenideTest {

    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
