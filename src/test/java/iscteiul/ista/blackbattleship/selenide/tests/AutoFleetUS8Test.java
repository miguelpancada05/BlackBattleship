package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.regrasarmasfrota.BaseSelenideTest;
import iscteiul.ista.blackbattleship.regrasarmasfrota.pages.BattleshipHomePage;
import iscteiul.ista.blackbattleship.regrasarmasfrota.pages.GameRoomPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.exactText;

/**
 * US8 — Frota posicionada automaticamente no início do jogo (versão Selenide).
 *
 * @author 122615
 */
@Epic("BlackBattleship")
@Feature("Regras, armas e frota (122615)")
@Owner("122615")
@DisplayName("US8 - Frota posicionada automaticamente no início do jogo")
public class AutoFleetUS8Test extends BaseSelenideTest {

    /** Número de células de uma frota completa (navios de 5, 4, 3, 3 e 2). */
    private static final int FULL_FLEET_CELLS = 17;

    @Test
    @Story("US8 - Frota posicionada automaticamente no início do jogo")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Ao iniciar uma partida contra o robot, a frota completa já está na grelha do jogador.")
    @DisplayName("Ao iniciar contra o robot, a frota completa já está na grelha do jogador")
    void fleetIsPlacedAutomatically() {
        GameRoomPage room = BattleshipHomePage.openPage()
                .declineCookiesIfPresent()
                .startGameVsRobot("Rodrigo122615");

        room.myBoardTitle.shouldHave(exactText("Your boats"));
        room.myShipCells.shouldHave(size(FULL_FLEET_CELLS));
    }
}
