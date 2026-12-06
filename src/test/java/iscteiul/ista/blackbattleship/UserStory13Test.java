package iscteiul.ista.blackbattleship;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit para validação de aceitação da User Story 13
 * seguindo o padrão Page Object Model.
 */
public class UserStory13Test {

    private WebDriver driver;
    private UserStory13 userStory13Page;

    /**
     * Inicializa o WebDriver Chrome e a Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory13Page = new UserStory13(driver);
    }

    /**
     * Fecha a sessão do browser após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa o fluxo de iniciar uma partida contra o robot, abandonar o jogo,
     * confirmar a desistência e regressar à página inicial.
     */
    @Test
    public void testAbandonMatch() {
        userStory13Page.openBattleshipPage();
        userStory13Page.setBrowserWindowSize(637, 768);
        userStory13Page.startGameAgainstRobot();
        userStory13Page.clickAbortGame();
        userStory13Page.confirmAbortGame();

        assertTrue(userStory13Page.isHomePageDisplayed(),
                "O utilizador deveria regressar à página inicial após confirmar a desistência.");
    }
}