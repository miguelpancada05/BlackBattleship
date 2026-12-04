package iscteiul.ista.blackbattleship;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPageTest {
    private WebDriver driver;
    private MainPage mainPage;

@BeforeEach    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.jetbrains.com/");

        mainPage = new MainPage(driver);
    // Fecha o aviso de cookies (aparece sempre num Chrome "limpo" aberto pelo Selenium)
    try {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(mainPage.cookieAllowButton));
        mainPage.closePopUp();
    } catch (Exception e) {
        // Se o aviso não aparecer, segue em frente
    }
    }

@AfterEach    public void tearDown() {
        driver.quit();
    }

    @Test
    public void search() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        mainPage.searchButton.click();

        // Caixa de pesquisa do cabeçalho
        WebElement searchField = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[data-test-id='search-input']")));
        searchField.sendKeys("Selenium");
        // Pausa "humana": o site só regista o texto pouco depois de se parar de escrever
        Thread.sleep(1500);
        searchField.sendKeys(Keys.ENTER);

        // Depois do Enter abre a camada de resultados (?s=full), com outra caixa (placeholder "Search").
        // O texto fica na propriedade "value" do <input> (getDomProperty), não no atributo HTML.
        By resultsField = By.cssSelector("input[data-test-id='search-input'][placeholder='Search']");
        wait.until(d -> "Selenium".equals(d.findElement(resultsField).getDomProperty("value")));
        assertEquals("Selenium", driver.findElement(resultsField).getDomProperty("value"));
    }

    @Test
    public void toolsMenu() {
        mainPage.toolsMenu.click();

        WebElement menuPopup = driver.findElement(By.cssSelector("div[data-test='main-submenu']"));
        assertTrue(menuPopup.isDisplayed());
    }

    @Test
    public void navigationToAllTools() {
        mainPage.seeDeveloperToolsButton.click();
        mainPage.findYourToolsButton.click();

        WebElement productsList = driver.findElement(By.cssSelector("div.products-overview-page"));        assertTrue(productsList.isDisplayed());
assertEquals("All Developer Tools and Products by JetBrains", driver.getTitle());    }
}
