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
 * Page Object Class correspondente à User Story 14:
 * Aceder à opção de criação de torneios ("Create tournament") a partir da página principal.
 */
public class UserStory14 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButton = By.cssSelector("button.fc-cta-consent, .fc-cta-consent");
    private final By createTournamentButton = By.cssSelector(".position-relative > .front");
    private final By tournamentPageHeading = By.cssSelector("h1");

    /**
     * Construtor da Page Object Class para a User Story 14.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory14(WebDriver driver) {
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
     * Clicar na opção "Create tournament" na página principal.
     */
    public void clickCreateTournament() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(createTournamentButton));
        btn.click();
        pause(1500);
    }

    /**
     * Confirmar que a página de criação/configuração de torneio foi carregada.
     *
     * @return true se o cabeçalho principal da página de torneio estiver visível
     */
    public boolean isTournamentPageDisplayed() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(tournamentPageHeading));
        pause(1000);
        return heading.isDisplayed();
    }
}