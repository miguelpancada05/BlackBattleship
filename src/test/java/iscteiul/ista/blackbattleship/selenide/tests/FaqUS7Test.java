package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.regrasarmasfrota.BaseSelenideTest;
import iscteiul.ista.blackbattleship.regrasarmasfrota.pages.BattleshipHomePage;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

/**
 * US7 — Consultar as perguntas frequentes (FAQ) (versão Selenide).
 *
 * @author 122615
 */
@Epic("BlackBattleship")
@Feature("Regras, armas e frota (122615)")
@Owner("122615")
@DisplayName("US7 - Consultar as perguntas frequentes (FAQ)")
public class FaqUS7Test extends BaseSelenideTest {

    private static final String QUESTION = "How many ships are in Battleship?";

    @Test
    @Story("US7 - Consultar as perguntas frequentes (FAQ)")
    @Severity(SeverityLevel.MINOR)
    @Description("A secção de FAQ responde à pergunta sobre o número de navios.")
    @DisplayName("A FAQ responde à pergunta sobre o número de navios")
    void faqAnswersNumberOfShips() {
        BattleshipHomePage home = BattleshipHomePage.openPage().declineCookiesIfPresent();

        home.scrollToFaq();

        home.faqTitle.shouldHave(exactText("Frequently asked questions"));
        home.faqQuestion(QUESTION).shouldBe(visible);
        home.faqAnswer(QUESTION).shouldHave(text("five ships"));
    }
}
