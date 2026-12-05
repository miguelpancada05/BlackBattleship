package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US3 — Procurar partida online contra adversário aleatório.
 *
 * @author 122650
 */
@DisplayName("US3 - Jogar online contra adversário aleatório")
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory3(driver);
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
    @DisplayName("Clicar em 'Play online' inicia a procura de adversário ou abre a sala")
    void playOnlineStartsMatchmaking() {
        page.startRandomOnlineMatch("Jogador122650");

        assertTrue(page.isSearchingOrInRoom(), "Devia abrir o diálogo de procura de jogador ou entrar numa sala");
    }
}