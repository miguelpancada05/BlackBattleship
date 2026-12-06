package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US5 — Consultar as regras do jogo.
 *
 * @author 122615
 */
@DisplayName("US5 - Consultar as regras do jogo")
public class UserStory5Test {

    private WebDriver driver;
    private UserStory5 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory5(driver);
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
    @DisplayName("A página mostra as regras com a grelha 10x10 e a frota de cinco navios")
    void rulesSectionIsShown() {
        page.scrollToRules();

        assertEquals("Rules of Battleship game online", page.getRulesTitle());
        String rules = page.getRulesText();
        assertTrue(rules.contains("10x10 grid"), "As regras deviam indicar a grelha 10x10");
        assertTrue(rules.contains("fleet of five ships"), "As regras deviam indicar a frota de cinco navios");
    }
}
