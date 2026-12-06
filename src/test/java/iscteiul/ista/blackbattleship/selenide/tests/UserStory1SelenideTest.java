package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("US1 (Selenide) - Definir o nickname do jogador")
public class UserStory1SelenideTest extends BaseSelenideTest {

    @Test
    @DisplayName("Introduzir nickname valido e entrar na sala de jogo")
    void testDefinirNickname() {
        BattleshipSelenidePage page = open(BattleshipSelenidePage.URL, BattleshipSelenidePage.class);
        page.declineCookiesIfPresent();
        page.startGameVsRobot("Jogador122650");

        assertTrue(page.isInGameRoom());
    }
}