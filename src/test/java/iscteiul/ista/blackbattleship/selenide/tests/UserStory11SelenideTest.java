package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory11Page;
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
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes Selenide da user story US11 — Visualizar o estado de um navio afundado.
 *
 * @author 122652
 */
@Epic("BlackBattleship – papergames.io")
@Feature("US11 - Visualizar navio afundado")
@Owner("122652")
@DisplayName("US11 (Selenide) - Visualizar estado de navio afundado")
class UserStory11SelenideTest extends BaseSelenideTest {

    private UserStory11Page page;

    @BeforeEach
    void startGame() {
        page = open(BattleshipSelenidePage.URL, UserStory11Page.class);
        page.declineCookiesIfPresent();
        Allure.step("Configurar tempo ilimitado", () -> page.configureUnlimitedTime());
        Allure.step("Iniciar uma partida contra o robot", () -> page.startGameVsRobot(NICKNAME));
    }

    @Test
    @Story("Estado inicial do tabuleiro")
    @Severity(SeverityLevel.MINOR)
    @Description("No início da partida não há acertos nem navios afundados no tabuleiro do adversário.")
    @DisplayName("No início da partida não há navios afundados")
    void noShipSunkAtStart() {
        assertFalse(page.isAnyShipSunk());
        page.hitCells().shouldHave(size(0));
    }

    @Test
    @Story("Afundar um navio")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Ao atingir todas as células de um navio, estas passam a mostrar a caveira de navio afundado.")
    @DisplayName("Ao atingir todas as células de um navio, este fica marcado como afundado")
    void shipIsMarkedAsSunk() {
        boolean sunk = Allure.step("Disparar até afundar um navio (máx. 100 tiros)",
                () -> page.fireUntilShipSunk(100));

        assertTrue(sunk, "Devia ter afundado pelo menos um navio");
        page.destroyedCells().shouldHave(sizeGreaterThanOrEqual(2));
        assertTrue(page.hitCells().size() >= page.destroyedCells().size());
    }
}
