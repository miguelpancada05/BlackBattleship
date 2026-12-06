package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory9Page;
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

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

/**
 * Testes Selenide da user story US9 — Configurar as definições da partida contra o robot.
 *
 * @author 122652
 */
@Epic("BlackBattleship – papergames.io")
@Feature("US9 - Configurar as definições da partida")
@Owner("122652")
@DisplayName("US9 (Selenide) - Configurar as definições da partida contra o robot")
class UserStory9SelenideTest extends BaseSelenideTest {

    private UserStory9Page page;

    @BeforeEach
    void openGamePage() {
        // Page Factory: o Selenide abre a página e inicializa os campos @FindBy do Page Object
        page = open(BattleshipSelenidePage.URL, UserStory9Page.class);
        page.declineCookiesIfPresent();
    }

    @Test
    @Story("Abrir as definições do modo robot")
    @Severity(SeverityLevel.NORMAL)
    @Description("A engrenagem do botão 'Play vs robot' abre o diálogo 'Game settings' com o tempo por turno e os minutos por jogador.")
    @DisplayName("A engrenagem do 'Play vs robot' abre o diálogo com o tempo por turno e os minutos por jogador")
    void openSettingsShowsTimeOptions() {
        Allure.step("Abrir as definições do modo robot", () -> page.openRobotSettings());

        Allure.step("Verificar as opções de tempo", () -> {
            page.settingsDialog().shouldBe(visible);
            page.timePerTurn().shouldHave(text("Time per turn:"));
            page.minutesPerPlayer().shouldHave(text("Minutes per player:"));
        });
    }

    @Test
    @Story("Jogar sem limite de tempo")
    @Severity(SeverityLevel.CRITICAL)
    @Description("'Set unlimited time' muda o tempo por turno e os minutos por jogador para 'Unlimited'.")
    @DisplayName("'Set unlimited time' muda o tempo por turno e os minutos por jogador para ilimitado")
    void setUnlimitedTime() {
        Allure.step("Abrir as definições e escolher tempo ilimitado", () -> {
            page.openRobotSettings();
            page.setUnlimitedTime();
        });

        Allure.step("Verificar que o tempo passou a ilimitado", () -> {
            page.timePerTurn().shouldHave(exactText("Time per turn: Unlimited"));
            page.minutesPerPlayer().shouldHave(exactText("Minutes per player: Unlimited"));
        });
    }

    @Test
    @Story("Guardar as definições")
    @Severity(SeverityLevel.NORMAL)
    @Description("Depois de guardar, o diálogo fecha e as definições continuam memorizadas ao reabri-lo.")
    @DisplayName("Depois de guardar, as definições ficam memorizadas ao reabrir o diálogo")
    void savedSettingsArePersisted() {
        Allure.step("Configurar tempo ilimitado e guardar", () -> page.configureUnlimitedTime());
        page.settingsDialog().shouldBe(hidden);

        Allure.step("Reabrir as definições e verificar que o tempo continua ilimitado", () -> {
            page.openRobotSettings();
            page.timePerTurn().shouldHave(exactText("Time per turn: Unlimited"));
        });
    }
}
