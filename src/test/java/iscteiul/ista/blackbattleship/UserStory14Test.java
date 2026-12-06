package iscteiul.ista.blackbattleship;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit para validação de aceitação da User Story 14
 * seguindo o padrão Page Object Model.
 */
public class UserStory14Test {

    private WebDriver driver;
    private UserStory14 userStory14Page;

    /**
     * Inicializa o WebDriver Chrome e a Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory14Page = new UserStory14(driver);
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
     * Testa o acesso à página de criação de torneios a partir do menu principal.
     */
    @Test
    public void testCreateTournamentNavigation() {
        userStory14Page.openBattleshipPage();
        userStory14Page.setBrowserWindowSize(637, 768);
        userStory14Page.clickCreateTournament();

        assertTrue(userStory14Page.isTournamentPageDisplayed(),
                "O título da página de criação de torneios deveria estar visível.");
    }
}