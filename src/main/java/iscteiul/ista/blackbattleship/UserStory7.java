package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class da user story US7 — Consultar as perguntas frequentes (FAQ).
 * <p>
 * Gerada a partir do cenário {@code UserStoryTest7} do ficheiro {@code TestSuite_122615.side}.
 *
 * @author 122615
 */
public class UserStory7 extends BattleshipPage {

    /** Título da secção das perguntas frequentes. */
    private static final By FAQ_TITLE = By.xpath("//h2[normalize-space()='Frequently asked questions']");

    /**
     * Cria o Page Object.
     *
     * @param driver WebDriver já criado pela classe de teste
     */
    public UserStory7(WebDriver driver) {
        super(driver);
    }

    /** Faz scroll até à secção das perguntas frequentes. */
    public void scrollToFaq() {
        WebElement title = wait.until(ExpectedConditions.presenceOfElementLocated(FAQ_TITLE));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", title);
        pause();
    }

    /** @return texto do título da secção das perguntas frequentes */
    public String getFaqTitle() {
        return driver.findElement(FAQ_TITLE).getText().trim();
    }

    /**
     * @param question texto exato da pergunta
     * @return {@code true} se a pergunta existir na secção de FAQ
     */
    public boolean hasQuestion(String question) {
        return !driver.findElements(questionLocator(question)).isEmpty();
    }

    /**
     * @param question texto exato da pergunta
     * @return texto da resposta (parágrafo a seguir à pergunta)
     */
    public String getAnswer(String question) {
        return driver.findElement(By.xpath("//h3[normalize-space()=\"" + question + "\"]/following-sibling::p[1]")).getText();
    }

    private By questionLocator(String question) {
        return By.xpath("//h3[normalize-space()=\"" + question + "\"]");
    }
}
