package iscteiul.ista.blackbattleship.selenide.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory16Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testes de aceitação (Selenide + Allure) para a User Story 16.
 *
 * @author 129787
 */
@Feature("Batalha Naval - Parte 2 (Selenide)")
public class UserStory16Test {

    private UserStory16Page page;

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        page = open(BattleshipSelenidePage.URL, UserStory16Page.class);
        page.declineCookiesIfPresent();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("US16 - Alterar idioma")
    @Description("Altera o idioma da interface da Batalha Naval para Português através do menu de definições.")
    public void testChangeLanguageToPortuguese() {
        page.openSettingsMenu();
        page.openLanguageDropdown();
        page.selectPortugueseLanguage();

        assertEquals("Jogar contra robô", page.getPlayVsRobotButtonText(),
                "O texto do botão principal deveria mudar para 'Jogar contra robô'.");
    }
}
