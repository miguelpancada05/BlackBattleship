package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da user story US4 — Criar sala privada para jogar com um amigo.
 *
 * @author 122650
 */
public class UserStory4 extends BattleshipPage {

    private static final By PLAY_WITH_FRIEND =
            By.xpath("//button[contains(@class,'btn-lg') and contains(.,'Play with a friend')]");
    private static final By INVITE_LINK_INPUT =
            By.cssSelector("mat-dialog-container input[readonly], input[value*='papergames.io']");

    public UserStory4(WebDriver driver) {
        super(driver);
    }

    /** Clica em "Play with a friend" e preenche o nickname se o diálogo aparecer. */
    public void createPrivateRoom(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_WITH_FRIEND)).click();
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
                ExpectedConditions.visibilityOfElementLocated(INVITE_LINK_INPUT),
                ExpectedConditions.urlContains("/r/")
        ));
        pause();
    }

    /** @return {@code true} se o link de convite ou o URL da sala privada estiverem disponíveis */
    public boolean hasPrivateRoomLink() {
        if (isInGameRoom()) {
            return true;
        }
        return !driver.findElements(INVITE_LINK_INPUT).isEmpty()
                && driver.findElement(INVITE_LINK_INPUT).getAttribute("value").contains("http");
    }
}