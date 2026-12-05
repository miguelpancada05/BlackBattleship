package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US1 — Definir o nickname do jogador antes de jogar.
 *
 * @author 122650
 */
@DisplayName("US1 - Definir o nickname do jogador")
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory1(driver);
        page.open();
        page.declineCookiesIfPresent();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Introduzir o nickname no diálogo 'Who are you?' permite entrar na sala com esse nome")
    void submitNicknameDisplaysPlayerName() {
        String nickname = "Jogador122650";
        page.submitNickname(nickname);

        assertTrue(page.isInGameRoom(), "Devia entrar na sala de jogo após confirmar o nickname");
        assertTrue(page.isNicknameDisplayed(nickname), "O nickname escolhido devia aparecer na página");
    }
}