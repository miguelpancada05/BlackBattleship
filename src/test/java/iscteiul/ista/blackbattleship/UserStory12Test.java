package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US12 — Enviar mensagens no chat da partida.
 * <p>
 * Cenário UserStoryTest12 (TestSuite_122652.side): numa partida contra o robot,
 * escrever uma mensagem no chat, enviá-la e verificar que aparece na conversa.
 *
 * @author 122652
 */
@DisplayName("US12 - Enviar mensagens no chat da partida")
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory12(driver);
        page.open();
        page.declineCookiesIfPresent();
        page.configureUnlimitedTime();
        page.startGameVsRobot("Goncalo122652");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("O chat está disponível durante a partida contra o robot")
    void chatIsAvailable() {
        assertTrue(page.isChatVisible());
    }

    @Test
    @DisplayName("Uma mensagem enviada aparece na conversa e a caixa fica vazia")
    void sentMessageAppearsInChat() {
        page.sendMessage("Boa sorte!");

        assertTrue(page.getMessagesText().contains("Boa sorte!"));
        assertEquals("", page.getPendingText());
    }

    @Test
    @DisplayName("Várias mensagens ficam todas na conversa")
    void severalMessagesAppearInChat() {
        page.sendMessage("Olá robot");
        page.sendMessage("Vou ganhar!");

        String messages = page.getMessagesText();
        assertTrue(messages.contains("Olá robot"));
        assertTrue(messages.contains("Vou ganhar!"));
    }
}
