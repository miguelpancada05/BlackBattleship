package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US11 — Visualizar estado de navio afundado.
 * <p>
 * Cenário UserStoryTest11 (TestSuite_122652.side): numa partida contra o robot
 * (com tempo ilimitado), disparar até afundar um navio e verificar a indicação visual.
 *
 * @author 122652
 */
@DisplayName("US11 - Visualizar estado de navio afundado")
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory11(driver);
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
    @DisplayName("No início da partida não há navios afundados")
    void noShipSunkAtStart() {
        assertFalse(page.isAnyShipSunk());
        assertEquals(0, page.countHitCells());
    }

    @Test
    @DisplayName("Ao atingir todas as células de um navio, este fica marcado como afundado")
    void shipIsMarkedAsSunk() {
        boolean sunk = page.fireUntilShipSunk(100);

        assertTrue(sunk, "Devia ter afundado pelo menos um navio");
        assertTrue(page.countDestroyedCells() >= 2, "O navio mais pequeno tem 2 células");
        assertTrue(page.countHitCells() >= page.countDestroyedCells());
    }
}
