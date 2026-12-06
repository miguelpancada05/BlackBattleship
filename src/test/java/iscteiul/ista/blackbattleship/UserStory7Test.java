package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da user story US7 — Consultar as perguntas frequentes (FAQ).
 *
 * @author 122615
 */
@DisplayName("US7 - Consultar as perguntas frequentes (FAQ)")
public class UserStory7Test {

    private static final String QUESTION = "How many ships are in Battleship?";

    private WebDriver driver;
    private UserStory7 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory7(driver);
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
    @DisplayName("A FAQ responde à pergunta sobre o número de navios")
    void faqAnswersNumberOfShips() {
        page.scrollToFaq();

        assertEquals("Frequently asked questions", page.getFaqTitle());
        assertTrue(page.hasQuestion(QUESTION), "A FAQ devia ter a pergunta sobre o número de navios");
        assertTrue(page.getAnswer(QUESTION).contains("five ships"), "A resposta devia indicar cinco navios");
    }
}
