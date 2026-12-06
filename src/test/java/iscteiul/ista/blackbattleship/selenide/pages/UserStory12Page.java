package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide) da user story US12 — Enviar mensagens no chat da partida.
 * <p>
 * O chat fica na coluna da direita da sala de jogo e só é visível em janelas largas.
 *
 * @author 122652
 */
public class UserStory12Page extends BattleshipSelenidePage {

    /** Caixa de texto do chat. */
    @FindBy(css = "textarea[formcontrolname='message']")
    private SelenideElement chatInput;

    /** Botão de enviar a mensagem. */
    @FindBy(css = "button[aria-label='Send message']")
    private SelenideElement sendButton;

    /** Zona onde aparecem as mensagens enviadas. */
    @FindBy(css = "app-chat .message-container")
    private SelenideElement messages;

    /** @return a caixa de texto do chat */
    public SelenideElement chatInput() {
        return chatInput;
    }

    /** @return a zona das mensagens do chat */
    public SelenideElement messages() {
        return messages;
    }

    /**
     * Escreve uma mensagem no chat e envia-a com o botão de enviar.
     *
     * @param message texto da mensagem
     */
    public void sendMessage(String message) {
        // sem clicar na caixa: um anúncio em vídeo flutuante pode estar por cima dela
        chatInput.shouldBe(visible).sendKeys(message);
        pause();
        try {
            sendButton.shouldBe(visible).toWebElement().click();
        } catch (ElementClickInterceptedException e) {
            // o anúncio tapa o botão: clica-se através de JavaScript
            sendButton.click(ClickOptions.usingJavaScript());
        }
        messages.shouldHave(text(message));
        pause();
    }

    /** @return texto que está por enviar na caixa do chat */
    public String getPendingText() {
        return chatInput.getValue();
    }
}
