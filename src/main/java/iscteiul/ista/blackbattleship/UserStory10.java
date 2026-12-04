package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class da user story US10 — Efetuar disparo no tabuleiro adversário.
 * <p>
 * Representa a sala de jogo contra o robot: o tabuleiro do adversário e as suas células
 * ({@code td.cell-LINHA-COLUNA}). Um tiro na água fica marcado com {@code .no-hit};
 * um tiro certeiro com {@code .hit}.
 *
 * @author 122652
 */
public class UserStory10 extends BattleshipPage {

    /**
     * @param driver WebDriver já criado pela classe de teste
     */
    public UserStory10(WebDriver driver) {
        super(driver);
    }

    /**
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return {@code true} se o tiro nessa célula tiver caído na água
     */
    public boolean isMiss(int row, int column) {
        return !driver.findElements(By.cssSelector(
                ".opponent app-battleship-board td.cell-" + row + "-" + column + " .no-hit")).isEmpty();
    }

    /**
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return {@code true} se o tiro nessa célula tiver acertado num navio
     */
    public boolean isHit(int row, int column) {
        return !driver.findElements(By.cssSelector(
                ".opponent app-battleship-board td.cell-" + row + "-" + column + " .hit")).isEmpty();
    }

    /** @return número de células do tabuleiro do adversário que já receberam um tiro */
    public int countShotCells() {
        return driver.findElements(By.cssSelector(
                ".opponent app-battleship-board td .no-hit, .opponent app-battleship-board td .hit")).size();
    }
}
