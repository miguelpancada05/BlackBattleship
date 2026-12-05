package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class da user story US12 — Enviar mensagens no chat da partida.
 * <p>
 * Representa o chat da sala de jogo, que fica na coluna da direita e só é visível
 * em janelas largas (por isso a classe de teste maximiza a janela).
 *
 * @author 122652
 */
public class UserStory12 extends BattleshipPage {

    /** Caixa de texto do chat. */
    private static final By CHAT_INPUT = By.cssSelector("textarea[formcontrolname='message']");
    /** Botão de enviar a mensagem. */
    private static final By SEND_BUTTON = By.cssSelector("button[aria-label='Send message']");
    /** Zona onde aparecem as mensagens enviadas. */
    private static final By MESSAGES = By.cssSelector("app-chat .message-container");

    /**
     * @param driver WebDriver já criado pela classe de teste
     */
    public UserStory12(WebDriver driver) {
        super(driver);
    }

    /** @return {@code true} se a caixa do chat estiver visível */
    public boolean isChatVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(CHAT_INPUT)).isDisplayed();
    }

    /**
     * Escreve uma mensagem no chat e envia-a com o botão de enviar.
     *
     * @param message texto da mensagem
     */
    public void sendMessage(String message) {
        // Não se clica na caixa: um anúncio em vídeo que flutua no canto inferior direito
        // pode estar por cima dela e intercetar o clique. O sendKeys dá foco à caixa sozinho.
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(CHAT_INPUT));
        input.sendKeys(message);
        pause();
        WebElement send = driver.findElement(SEND_BUTTON);
        try {
            send.click();
        } catch (ElementClickInterceptedException e) {
            // o anúncio tapa o botão: clica-se através de JavaScript
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", send);
        }
        wait.until(ExpectedConditions.textToBePresentInElementLocated(MESSAGES, message));
        pause();
    }

    /** @return texto de todas as mensagens visíveis no chat */
    public String getMessagesText() {
        return driver.findElement(MESSAGES).getText();
    }

    /** @return texto que está por enviar na caixa do chat */
    public String getPendingText() {
        return driver.findElement(CHAT_INPUT).getDomProperty("value");
    }
}
