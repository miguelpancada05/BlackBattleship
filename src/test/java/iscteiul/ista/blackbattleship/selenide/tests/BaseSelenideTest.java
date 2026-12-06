package iscteiul.ista.blackbattleship.selenide.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

/**
 * Configuração comum dos testes Selenide do BlackBattleship.
 * <p>
 * Usa o Chrome numa janela larga (o chat só aparece em janelas largas) e regista cada
 * ação do Selenide como um passo no relatório Allure, com captura de ecrã em caso de falha.
 *
 * @author 122652
 */
abstract class BaseSelenideTest {

    /** Nickname usado quando o site o pede. */
    protected static final String NICKNAME = "Goncalo122652";

    @BeforeAll
    static void configureSelenide() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @AfterEach
    void closeBrowser() {
        Selenide.closeWebDriver();
    }
}
