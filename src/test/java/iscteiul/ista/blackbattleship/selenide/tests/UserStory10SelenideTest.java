package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory10Page;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes Selenide da user story US10 — Efetuar disparos no tabuleiro do adversário.
 *
 * @author 122652
 */
@Epic("BlackBattleship – papergames.io")
@Feature("US10 - Efetuar disparos")
@Owner("122652")
@DisplayName("US10 (Selenide) - Efetuar disparos no tabuleiro do adversário")
class UserStory10SelenideTest extends BaseSelenideTest {

    private UserStory10Page page;

    @BeforeEach
    void startGame() {
        page = open(BattleshipSelenidePage.URL, UserStory10Page.class);
        page.declineCookiesIfPresent();
        Allure.step("Configurar tempo ilimitado", () -> page.configureUnlimitedTime());
        Allure.step("Iniciar uma partida contra o robot", () -> page.startGameVsRobot(NICKNAME));
    }

    @Test
    @Story("Iniciar uma partida")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Iniciar uma partida contra o robot abre uma sala de jogo com o tabuleiro do adversário ainda sem tiros.")
    @DisplayName("Iniciar uma partida contra o robot abre uma sala de jogo com o tabuleiro do adversário")
    void gameRoomIsOpened() {
        assertTrue(page.isInGameRoom(), "Devia estar numa sala de jogo (/r/...)");
        page.shotCells().shouldHave(size(0));
    }

    @Test
    @Story("Disparar sobre uma célula")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Um disparo numa célula do adversário fica marcado como água ou como acerto num navio.")
    @DisplayName("Um disparo numa célula fica marcado como água ou como acerto")
    void shotIsRegistered() {
        Allure.step("Disparar sobre a célula (4, 4)", () -> page.fireAt(4, 4));

        assertTrue(page.isCellShot(4, 4));
        assertTrue(page.isMiss(4, 4) ^ page.isHit(4, 4), "A célula tem de ser água OU acerto");
    }

    @Test
    @Story("Disparar várias vezes")
    @Severity(SeverityLevel.NORMAL)
    @Description("Vários disparos em células diferentes ficam todos registados no tabuleiro do adversário.")
    @DisplayName("Vários disparos em células diferentes ficam todos registados")
    void severalShotsAreRegistered() {
        Allure.step("Disparar sobre as células (0, 0), (5, 5) e (9, 9)", () -> {
            page.fireAt(0, 0);
            page.fireAt(5, 5);
            page.fireAt(9, 9);
        });

        page.shotCells().shouldHave(size(3));
    }
}
