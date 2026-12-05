package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes de aceitação à página principal da JetBrains, usando o Page Object MainPage.
 */
public class MainPageTest {
    private WebDriver driver;
    private MainPage mainPage;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() throws InterruptedException {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.jetbrains.com/");

        mainPage = new MainPage(driver);
        Thread.sleep(2000);
        mainPage.closePopUp();
        Thread.sleep(1000);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /** Abre a pesquisa, escreve "Selenium" e verifica que o texto ficou na caixa. */
    @Test
    public void search() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.searchButton)).click();
        wait.until(ExpectedConditions.visibilityOf(mainPage.searchField));
        mainPage.searchField.sendKeys("Selenium");
        Thread.sleep(1000);

        assertEquals("Selenium", mainPage.searchField.getDomProperty("value"));
    }

    /** Clica no menu Products e verifica que o submenu aparece. */
    @Test
    public void toolsMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.productsMenuButton)).click();

        wait.until(ExpectedConditions.visibilityOf(mainPage.submenu));
        assertTrue(mainPage.submenu.isDisplayed());
    }

    /** Abre Products e clica no link de sugestão, verificando que chega à página de produtos. */
    @Test
    public void navigationToAllTools() {
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.productsMenuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.findYourToolsButton)).click();

        wait.until(ExpectedConditions.urlContains("/products"));
        assertTrue(driver.getCurrentUrl().contains("/products"));
    }
}
