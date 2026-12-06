package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class da user story US6 — Usar uma arma especial (grande míssil).
 * <p>
 * Gerada a partir do cenário {@code UserStoryTest6} do ficheiro {@code TestSuite_122615.side}.
 *
 * @author 122615
 */
public class UserStory6 extends BattleshipPage {

    /** Botão do grande míssil na barra de armas. */
    private static final By BIG_MISSILE_BUTTON =
            By.xpath("//button[contains(@class,'weapon-button') and .//img[@alt='missile']]");
    /** Contador de grandes mísseis disponíveis. */
    private static final By BIG_MISSILE_COUNT =
            By.xpath("//button[contains(@class,'weapon-button') and .//img[@alt='missile']]/span[contains(@class,'badge')]");

    /**
     * Cria o Page Object.
     *
     * @param driver WebDriver já criado pela classe de teste
     */
    public UserStory6(WebDriver driver) {
        super(driver);
    }

    /** @return número de grandes mísseis disponíveis, tal como aparece no contador */
    public int getBigMissileCount() {
        return Integer.parseInt(wait.until(
                ExpectedConditions.visibilityOfElementLocated(BIG_MISSILE_COUNT)).getText().trim());
    }

    /** Seleciona o grande míssil na barra de armas. */
    public void selectBigMissile() {
        wait.until(ExpectedConditions.elementToBeClickable(BIG_MISSILE_BUTTON)).click();
        pause();
    }

    /** @return {@code true} se o grande míssil estiver selecionado */
    public boolean isBigMissileSelected() {
        return driver.findElement(BIG_MISSILE_BUTTON).getAttribute("class").contains("is-selected");
    }

    /**
     * Dispara a arma selecionada sobre uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    public void fireSelectedWeaponAt(int row, int column) {
        WebElement cell = driver.findElement(opponentCell(row, column));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", cell);
        cell.click();
        pause();
        pause();
    }
}
