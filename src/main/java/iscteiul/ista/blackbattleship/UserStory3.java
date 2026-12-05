package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da user story US3 — Procurar partida online contra adversário aleatório.
 *
 * @author 122650
 */
public class UserStory3 extends BattleshipPage {

    private static final By PLAY_ONLINE_RANDOM =
            By.xpath("//button[contains(.,'Play online')]");
    private static final By SEARCHING_INDICATOR =
            By.xpath("//*[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'searching') or normalize-space()='Cancel']");

    public UserStory3(WebDriver driver) {
        super(driver);
    }

    /** Clica em "Play online with a random player" e preenche o nickname se pedido. */
    public void startRandomOnlineMatch(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_ONLINE_RANDOM)).click();
        try {
            WebElement nick = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
            nick.sendKeys(nickname);
            pause();
            driver.findElement(NICKNAME_CONTINUE).click();
        } catch (Exception e) {
            // nickname já definido
        }
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(SEARCHING_INDICATOR),
                ExpectedConditions.urlContains("/r/")
        ));
        pause();
    }

    /** @return {@code true} se entrou em fila de procura ou diretamente numa sala de jogo */
    public boolean isSearchingOrInRoom() {
        return isInGameRoom() || !driver.findElements(SEARCHING_INDICATOR).isEmpty();
    }
}