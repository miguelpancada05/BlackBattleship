package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US2 — Iniciar partida contra o robot (AI).
 *
 * @author 122650
 */
@DisplayName("US2 - Jogar contra o robot (AI)")
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory2(driver);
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
    @DisplayName("Clicar em 'Play vs robot' abre a sala de jogo com o tabuleiro visível")
    void startVsRobotOpensBoard() {
        page.startGameVsRobot("Jogador122650");

        assertTrue(page.isInGameRoom(), "O URL devia mudar para uma sala de jogo (/r/)");
        assertTrue(page.isBoardDisplayed(), "O tabuleiro de Batalha Naval devia estar visível");
    }
}