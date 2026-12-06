package iscteiul.ista.blackbattleship;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe de testes JUnit para validação de aceitação da User Story 16
 * seguindo o padrão Page Object Model.
 */
public class UserStory16Test {

    private WebDriver driver;
    private UserStory16 userStory16Page;

    /**
     * Inicializa o WebDriver Chrome e a Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        userStory16Page = new UserStory16(driver);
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
     * Testa a alteração do idioma da interface para Português através do menu de definições.
     */
    @Test
    public void testChangeLanguageToPortuguese() {
        userStory16Page.openBattleshipPage();
        userStory16Page.setBrowserWindowSize(637, 768);
        userStory16Page.openSettingsMenu();
        userStory16Page.openLanguageDropdown();
        userStory16Page.selectPortugueseLanguage();

        assertEquals("Jogar contra robô", userStory16Page.getPlayVsRobotButtonText(),
                "O texto do botão principal deveria mudar para 'Jogar contra robô'.");
    }
}