package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class da user story US8 — Frota posicionada automaticamente no início do jogo.
 * <p>
 * Gerada a partir do cenário {@code UserStoryTest8} do ficheiro {@code TestSuite_122615.side}.
 *
 * @author 122615
 */
public class UserStory8 extends BattleshipPage {

    /** Título do tabuleiro do jogador ("Your boats"). */
    private static final By MY_BOARD_TITLE =
            By.xpath("//div[contains(@class,'current-player')]//div[contains(@class,'header')]");
    /** Células ocupadas por navios no tabuleiro do jogador. */
    private static final By MY_SHIP_CELLS = By.cssSelector("div.current-player div.ship-cell");

    /** Número de células de uma frota completa (navios de 5, 4, 3, 3 e 2). */
    public static final int FULL_FLEET_CELLS = 17;

    /**
     * Cria o Page Object.
     *
     * @param driver WebDriver já criado pela classe de teste
     */
    public UserStory8(WebDriver driver) {
        super(driver);
    }

    /** @return texto do título do tabuleiro do jogador */
    public String getMyBoardTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(MY_BOARD_TITLE)).getText().trim();
    }

    /** @return número de células ocupadas por navios na grelha do jogador */
    public int countMyShipCells() {
        wait.until(ExpectedConditions.presenceOfElementLocated(MY_SHIP_CELLS));
        return driver.findElements(MY_SHIP_CELLS).size();
    }
}
