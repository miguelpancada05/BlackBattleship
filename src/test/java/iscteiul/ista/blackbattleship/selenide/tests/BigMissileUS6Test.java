package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.regrasarmasfrota.BaseSelenideTest;
import iscteiul.ista.blackbattleship.regrasarmasfrota.pages.BattleshipHomePage;
import iscteiul.ista.blackbattleship.regrasarmasfrota.pages.GameRoomPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.exactText;

/**
 * US6 — Usar uma arma especial (grande míssil) (versão Selenide).
 *
 * @author 122615
 */
@Epic("BlackBattleship")
@Feature("Regras, armas e frota (122615)")
@Owner("122615")
@DisplayName("US6 - Usar uma arma especial (grande míssil)")
public class BigMissileUS6Test extends BaseSelenideTest {

    @Test
    @Story("US6 - Usar uma arma especial (grande míssil)")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Disparar o grande míssil sobre o tabuleiro do robot gasta uma das 2 unidades iniciais.")
    @DisplayName("Disparar o grande míssil gasta uma das 2 unidades iniciais")
    void firingBigMissileUsesOneUnit() {
        GameRoomPage room = BattleshipHomePage.openPage()
                .declineCookiesIfPresent()
                .startGameVsRobot("Rodrigo122615");

        room.waitForMyTurn();
        room.bigMissileCount.shouldHave(exactText("2"));

        room.selectBigMissile();
        room.bigMissileButton.shouldHave(cssClass("is-selected"));

        room.fireAt(4, 4);

        room.bigMissileCount.shouldHave(exactText("1"));
    }
}
