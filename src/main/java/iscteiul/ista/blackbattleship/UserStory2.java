package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class da user story US2 — Iniciar partida contra o robot (AI).
 *
 * @author 122650
 */
public class UserStory2 extends BattleshipPage {

    private static final By PLAYER_BOARD = By.cssSelector(".player app-battleship-board, app-battleship-board");

    public UserStory2(WebDriver driver) {
        super(driver);
    }

    /** @return {@code true} se o tabuleiro de jogo contra o robot estiver visível */
    public boolean isBoardDisplayed() {
        return !driver.findElements(PLAYER_BOARD).isEmpty()
                && driver.findElement(PLAYER_BOARD).isDisplayed();
    }
}