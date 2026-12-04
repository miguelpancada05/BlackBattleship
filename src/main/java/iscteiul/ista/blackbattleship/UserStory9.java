package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class da user story US9 — Configurar as definições da partida contra o robot.
 * <p>
 * Representa o diálogo "Game settings" aberto pela engrenagem do botão "Play vs robot",
 * onde se escolhe o tempo por turno, os minutos por jogador e quem joga primeiro.
 *
 * @author 122652
 */
public class UserStory9 extends BattleshipPage {

    /** Linha "Time per turn: ..." do diálogo de definições. */
    private static final By TIME_PER_TURN =
            By.xpath("//mat-dialog-container//*[contains(normalize-space(.),'Time per turn:') and not(*[contains(normalize-space(.),'Time per turn:')])]");
    /** Linha "Minutes per player: ..." do diálogo de definições. */
    private static final By MINUTES_PER_PLAYER =
            By.xpath("//mat-dialog-container//*[contains(normalize-space(.),'Minutes per player:') and not(*[contains(normalize-space(.),'Minutes per player:')])]");

    /**
     * @param driver WebDriver já criado pela classe de teste
     */
    public UserStory9(WebDriver driver) {
        super(driver);
    }

    /** @return {@code true} se o diálogo "Game settings" estiver visível */
    public boolean isSettingsDialogVisible() {
        return !driver.findElements(SETTINGS_DIALOG).isEmpty()
                && driver.findElement(SETTINGS_DIALOG).isDisplayed();
    }

    /** @return texto da linha do tempo por turno (ex.: "Time per turn: 40 seconds") */
    public String getTimePerTurn() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(TIME_PER_TURN)).getText().trim();
    }

    /** @return texto da linha dos minutos por jogador (ex.: "Minutes per player: 3 minutes") */
    public String getMinutesPerPlayer() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(MINUTES_PER_PLAYER)).getText().trim();
    }
}
