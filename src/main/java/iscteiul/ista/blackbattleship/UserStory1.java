package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class da user story US1 — Definir o nickname do jogador antes de jogar.
 *
 * @author 122650
 */
public class UserStory1 extends BattleshipPage {

    private static final By NICKNAME_DIALOG = By.cssSelector("mat-dialog-container");

    public UserStory1(WebDriver driver) {
        super(driver);
    }

    /** Abre o diálogo de nickname clicando num modo de jogo e preenche o nome indicado. */
    public void submitNickname(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT)).click();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
        input.clear();
        input.sendKeys(nickname);
        pause();
        wait.until(ExpectedConditions.elementToBeClickable(NICKNAME_CONTINUE)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(NICKNAME_DIALOG));
        pause();
    }

    /** @return {@code true} se o nome do jogador estiver visível na página após confirmação */
    public boolean isNicknameDisplayed(String nickname) {
        return !driver.findElements(By.xpath("//*[contains(normalize-space(.),'" + nickname + "')]")).isEmpty();
    }
}