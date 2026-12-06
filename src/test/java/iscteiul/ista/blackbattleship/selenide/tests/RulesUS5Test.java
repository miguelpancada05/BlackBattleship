package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.regrasarmasfrota.BaseSelenideTest;
import iscteiul.ista.blackbattleship.regrasarmasfrota.pages.BattleshipHomePage;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.text;

/**
 * US5 — Consultar as regras do jogo (versão Selenide).
 *
 * @author 122615
 */
@Epic("BlackBattleship")
@Feature("Regras, armas e frota (122615)")
@Owner("122615")
@DisplayName("US5 - Consultar as regras do jogo")
public class RulesUS5Test extends BaseSelenideTest {

    @Test
    @Story("US5 - Consultar as regras do jogo")
    @Severity(SeverityLevel.NORMAL)
    @Description("A página do jogo mostra as regras com a grelha 10x10 e a frota de cinco navios.")
    @DisplayName("A página mostra as regras com a grelha 10x10 e a frota de cinco navios")
    void rulesSectionIsShown() {
        BattleshipHomePage home = BattleshipHomePage.openPage().declineCookiesIfPresent();

        home.scrollToRules();

        home.rulesTitle.shouldHave(exactText("Rules of Battleship game online"));
        home.rulesText.shouldHave(text("10x10 grid"), text("fleet of five ships"));
    }
}
