package iscteiul.ista.blackbattleship;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit para validação de aceitação da User Story 15
 * seguindo o padrão Page Object Model.
 */
public class UserStory15Test {

    private WebDriver driver;
    private UserStory15 userStory15Page;

    /**
     * Inicializa o WebDriver Chrome e a Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory15Page = new UserStory15(driver);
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
     * Testa a navegação até à tabela de classificação diária e valida a sua apresentação.
     */
    @Test
    public void testConsultLeaderboard() {
        userStory15Page.openBattleshipPage();
        userStory15Page.setBrowserWindowSize(637, 768);
        userStory15Page.clickSeeAllLeaderboard();

        assertTrue(userStory15Page.isLeaderboardDisplayed(),
                "A tabela de classificação diária deveria ser apresentada após clicar em 'See all'.");
    }
}
