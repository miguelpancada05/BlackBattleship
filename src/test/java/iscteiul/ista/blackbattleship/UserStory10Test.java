package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US10 — Efetuar disparo no tabuleiro adversário.
 * <p>
 * Cenário UserStoryTest10 (TestSuite_122652.side): iniciar uma partida contra o robot
 * (com tempo ilimitado) e disparar sobre células do tabuleiro do adversário.
 *
 * @author 122652
 */
@DisplayName("US10 - Efetuar disparo no tabuleiro adversário")
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory10(driver);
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
    @DisplayName("Iniciar uma partida contra o robot abre uma sala de jogo com o tabuleiro do adversário")
    void gameRoomIsOpened() {
        assertTrue(page.isInGameRoom());
        assertEquals(0, page.countShotCells(), "No início ainda não há tiros no tabuleiro do adversário");
    }

    @Test
    @DisplayName("Um disparo numa célula fica marcado como água ou como acerto")
    void shotIsRegistered() {
        page.fireAt(4, 4);

        assertTrue(page.isCellShot(4, 4));
        assertTrue(page.isMiss(4, 4) ^ page.isHit(4, 4), "A célula tem de ser água OU acerto");
    }

    @Test
    @DisplayName("Vários disparos em células diferentes ficam todos registados")
    void severalShotsAreRegistered() {
        page.fireAt(0, 0);
        page.fireAt(5, 5);
        page.fireAt(9, 9);

        assertEquals(3, page.countShotCells());
    }
}
