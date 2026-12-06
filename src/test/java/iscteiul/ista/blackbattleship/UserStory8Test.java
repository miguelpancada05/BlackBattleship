package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US8 — Frota posicionada automaticamente no início do jogo.
 *
 * @author 122615
 */
@DisplayName("US8 - Frota posicionada automaticamente no início do jogo")
public class UserStory8Test {

    private WebDriver driver;
    private UserStory8 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory8(driver);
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
    @DisplayName("Ao iniciar contra o robot, a frota completa já está na grelha do jogador")
    void fleetIsPlacedAutomatically() {
        page.startGameVsRobot("Rodrigo122615");

        assertEquals("Your boats", page.getMyBoardTitle());
        assertEquals(UserStory8.FULL_FLEET_CELLS, page.countMyShipCells(),
                "A frota completa (17 células) devia estar posicionada sem intervenção do jogador");
    }
}
