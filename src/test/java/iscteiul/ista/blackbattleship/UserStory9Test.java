package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US9 — Configurar as definições da partida contra o robot.
 * <p>
 * Cenário UserStoryTest9 (TestSuite_122652.side): abrir o jogo, recusar os cookies,
 * abrir as definições do "Play vs robot", ativar o tempo ilimitado e guardar.
 *
 * @author 122652
 */
@DisplayName("US9 - Configurar as definições da partida contra o robot")
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory9(driver);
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
    @DisplayName("A engrenagem do 'Play vs robot' abre o diálogo com o tempo por turno e os minutos por jogador")
    void openSettingsShowsTimeOptions() {
        page.openRobotSettings();

        assertTrue(page.isSettingsDialogVisible());
        assertTrue(page.getTimePerTurn().startsWith("Time per turn:"));
        assertTrue(page.getMinutesPerPlayer().startsWith("Minutes per player:"));
    }

    @Test
    @DisplayName("'Set unlimited time' muda o tempo por turno e os minutos por jogador para ilimitado")
    void setUnlimitedTime() {
        page.openRobotSettings();
        page.setUnlimitedTime();

        assertEquals("Time per turn: Unlimited", page.getTimePerTurn());
        assertEquals("Minutes per player: Unlimited", page.getMinutesPerPlayer());
    }

    @Test
    @DisplayName("Depois de guardar, as definições ficam memorizadas ao reabrir o diálogo")
    void savedSettingsArePersisted() {
        page.configureUnlimitedTime();
        assertFalse(page.isSettingsDialogVisible(), "O diálogo devia fechar ao guardar");

        page.openRobotSettings();
        assertEquals("Time per turn: Unlimited", page.getTimePerTurn());
    }
}
