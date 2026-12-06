package iscteiul.ista.blackbattleship.selenide.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory15Page;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação (Selenide + Allure) para a User Story 15.
 *
 * @author 129787
 */
@Feature("Batalha Naval - Parte 2 (Selenide)")
public class UserStory15Test {

    private UserStory15Page page;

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
        page = open(BattleshipSelenidePage.URL, UserStory15Page.class);
        page.declineCookiesIfPresent();
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    @Test
    @Story("US15 - Consultar leaderboard")
    @Description("Navega até à tabela de classificação diária da Batalha Naval e verifica a sua apresentação.")
    public void testConsultLeaderboard() {
        page.clickSeeAllLeaderboard();

        assertTrue(page.isLeaderboardDisplayed(),
                "A tabela de classificação diária deveria ser apresentada após clicar em 'See all'.");
    }
}