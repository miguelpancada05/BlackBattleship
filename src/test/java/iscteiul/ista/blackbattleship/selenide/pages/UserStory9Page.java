package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide) da user story US9 — Configurar as definições da partida contra o robot.
 * <p>
 * Representa o diálogo "Game settings" aberto pela engrenagem do botão "Play vs robot".
 *
 * @author 122652
 */
public class UserStory9Page extends BattleshipSelenidePage {

    /** Linha "Time per turn: ..." do diálogo de definições. */
    @FindBy(xpath = "//mat-dialog-container//*[contains(normalize-space(.),'Time per turn:') and not(*[contains(normalize-space(.),'Time per turn:')])]")
    private SelenideElement timePerTurn;

    /** Linha "Minutes per player: ..." do diálogo de definições. */
    @FindBy(xpath = "//mat-dialog-container//*[contains(normalize-space(.),'Minutes per player:') and not(*[contains(normalize-space(.),'Minutes per player:')])]")
    private SelenideElement minutesPerPlayer;

    /** @return o diálogo "Game settings" */
    public SelenideElement settingsDialog() {
        return settingsDialog;
    }

    /** @return a linha do tempo por turno (ex.: "Time per turn: 40 seconds") */
    public SelenideElement timePerTurn() {
        return timePerTurn;
    }

    /** @return a linha dos minutos por jogador (ex.: "Minutes per player: 3 minutes") */
    public SelenideElement minutesPerPlayer() {
        return minutesPerPlayer;
    }

    /** @return texto da linha do tempo por turno */
    public String getTimePerTurn() {
        return timePerTurn.shouldBe(visible).getText().trim();
    }

    /** @return texto da linha dos minutos por jogador */
    public String getMinutesPerPlayer() {
        return minutesPerPlayer.shouldBe(visible).getText().trim();
    }
}
