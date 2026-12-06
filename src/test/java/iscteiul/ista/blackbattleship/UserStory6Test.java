package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US6 — Usar uma arma especial (grande míssil).
 *
 * @author 122615
 */
@DisplayName("US6 - Usar uma arma especial (grande míssil)")
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory6(driver);
        page.open();
        page.declineCookiesIfPresent();
        page.startGameVsRobot("Rodrigo122615");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Disparar o grande míssil gasta uma das 2 unidades iniciais")
    void firingBigMissileUsesOneUnit() {
        page.waitForMyTurn();
        assertEquals(2, page.getBigMissileCount(), "O jogador devia começar com 2 grandes mísseis");

        page.selectBigMissile();
        assertTrue(page.isBigMissileSelected(), "O grande míssil devia ficar selecionado");

        page.fireSelectedWeaponAt(4, 4);

        assertEquals(1, page.getBigMissileCount(), "Depois do disparo devia restar 1 grande míssil");
    }
}
