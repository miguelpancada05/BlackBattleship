package iscteiul.ista.blackbattleship;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class correspondente à User Story 13:
 * Abandonar ou render-se numa partida de Batalha Naval contra o robot.
 */
public class UserStory13 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButton = By.cssSelector("button.fc-cta-consent, .fc-cta-consent");
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By visibleTextInputs = By.cssSelector("mat-dialog-container input[type='text'], input.input-xl[type='text']");
    private final By abortGameButton = By.xpath("//button[contains(.,'Abort game')]");
    private final By confirmAbortButton = By.xpath("//app-confirm-leave-dialog//footer/button[2] | (//button[@type='button'])[3]");
    private final By homeTitle = By.cssSelector(".h3");

    /**
     * Construtor da Page Object Class para a User Story 13.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory13(WebDriver driver) {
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
     * Começar jogo contra robot, preenchendo o nickname caso o browser abra uma sessão limpa.
     */
    public void startGameAgainstRobot() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        btn.click();
        pause(1500);

        List<WebElement> inputs = driver.findElements(visibleTextInputs);
        for (WebElement input : inputs) {
            if (input.isDisplayed() && input.isEnabled()) {
                input.clear();
                input.sendKeys("Jogador129787");
                pause(500);
                input.sendKeys(Keys.ENTER);
                pause(1500);
                break;
            }
        }
    }

    /**
     * Clicar em botão de desistir.
     */
    public void clickAbortGame() {
        WebElement abortBtn = wait.until(ExpectedConditions.elementToBeClickable(abortGameButton));
        abortBtn.click();
        pause(1000);
    }

    /**
     * Clicar no botão de confirmar desistência.
     */
    public void confirmAbortGame() {
        WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmAbortButton));
        confirmBtn.click();
        pause(1500);
    }

    /**
     * Verificar que voltámos à página inicial.
     *
     * @return true se o título principal da página inicial estiver visível
     */
    public boolean isHomePageDisplayed() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(homeTitle));
        return title.isDisplayed();
    }
}