package iscteiul.ista.blackbattleship;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente à User Story 15:
 * Consultar a tabela de classificação diária (Daily leaderboard) da Batalha Naval.
 */
public class UserStory15 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButton = By.cssSelector("button.fc-cta-consent, .fc-cta-consent");
    private final By seeAllLeaderboardLink = By.linkText("See all");
    private final By leaderboardHeader = By.cssSelector(".tvh__name");

    /**
     * Construtor da Page Object Class para a User Story 15.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory15(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Pausa auxiliar para simular o ritmo de utilização humana na interface gráfica.
     *
     * @param millis tempo de espera em milissegundos
     */
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Abrir página da Batalha Naval e aceitar o consentimento de cookies caso apareça.
     */
    public void openBattleshipPage() {
        driver.get("https://papergames.io/en/battleship");
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement consentBtn = shortWait.until(ExpectedConditions.elementToBeClickable(cookieConsentButton));
            consentBtn.click();
            pause(1000);
        } catch (TimeoutException ignored) {
            // O banner de cookies não apareceu nesta sessão
        }
    }

    /**
     * Selecionar tamanho da janela do navegador.
     *
     * @param width  largura da janela em píxeis
     * @param height altura da janela em píxeis
     */
    public void setBrowserWindowSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
        pause(500);
    }

    /**
     * Clicar em "See all" na Daily leaderboard.
     */
    public void clickSeeAllLeaderboard() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(seeAllLeaderboardLink));
        link.click();
        pause(1500);
    }

    /**
     * Verificar que a tabela de classificação foi apresentada.
     *
     * @return true se o cabeçalho da tabela de classificação estiver visível
     */
    public boolean isLeaderboardDisplayed() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(leaderboardHeader));
        pause(1000);
        return header.isDisplayed();
    }
}