package iscteiul.ista.blackbattleship.selenide.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory13Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação (Selenide + Allure) para a User Story 13.
 *
 * @author 129787
 */
@Feature("Batalha Naval - Parte 2 (Selenide)")
public class UserStory13Test {

    private UserStory13Page page;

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
        page = open(BattleshipSelenidePage.URL, UserStory13Page.class);
        page.declineCookiesIfPresent();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("US13 - Abandonar partida")
    @Description("Inicia uma partida contra o robot, abandona o jogo, confirma a desistência e regressa ao menu principal.")
    public void testAbandonMatch() {
        page.startGameVsRobot("Jogador129787");
        page.clickAbortGame();
        page.confirmAbortGame();

        assertTrue(page.isHomePageDisplayed(),
                "O utilizador deveria regressar à página inicial após abandonar a partida.");
    }
}