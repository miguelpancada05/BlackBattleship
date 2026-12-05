package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US4 — Criar sala privada para jogar com um amigo.
 *
 * @author 122650
 */
@DisplayName("US4 - Criar sala privada para jogar com um amigo")
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory4(driver);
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
    @DisplayName("Clicar em 'Play with a friend' cria uma sala privada com link de convite")
    void playWithFriendCreatesPrivateRoom() {
        page.createPrivateRoom("Jogador122650");

        assertTrue(page.hasPrivateRoomLink(), "Devia gerar uma sala privada ou link de convite para o amigo");
    }
}