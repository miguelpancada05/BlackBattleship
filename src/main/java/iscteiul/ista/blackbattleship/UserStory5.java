package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class da user story US5 — Consultar as regras do jogo.
 * <p>
 * Gerada a partir do cenário {@code UserStoryTest5} do ficheiro {@code TestSuite_122615.side}.
 *
 * @author 122615
 */
public class UserStory5 extends BattleshipPage {

    /** Título da secção das regras. */
    private static final By RULES_TITLE =
            By.xpath("//h2[normalize-space()='Rules of Battleship game online']");
    /** Primeiro parágrafo a seguir ao título das regras. */
    private static final By RULES_TEXT =
            By.xpath("//h2[normalize-space()='Rules of Battleship game online']/following-sibling::p[1]");

    /**
     * Cria o Page Object.
     *
     * @param driver WebDriver já criado pela classe de teste
     */
    public UserStory5(WebDriver driver) {
        super(driver);
    }

    /** Faz scroll até à secção das regras do jogo. */
    public void scrollToRules() {
        WebElement title = wait.until(ExpectedConditions.presenceOfElementLocated(RULES_TITLE));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", title);
        pause();
    }

    /** @return texto do título da secção das regras */
    public String getRulesTitle() {
        return driver.findElement(RULES_TITLE).getText().trim();
    }

    /** @return texto do primeiro parágrafo das regras */
    public String getRulesText() {
        return driver.findElement(RULES_TEXT).getText();
    }
}
