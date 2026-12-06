package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("US2 (Selenide) - Iniciar partida contra o robot")
public class UserStory2SelenideTest extends BaseSelenideTest {

    @Test
    @DisplayName("Iniciar jogo Play vs robot e carregar tabuleiro")
    void testPlayVsRobot() {
        BattleshipSelenidePage page = open(BattleshipSelenidePage.URL, BattleshipSelenidePage.class);
        page.declineCookiesIfPresent();
        page.startGameVsRobot("Jogador122650");

        assertTrue(page.isInGameRoom());
    }
}