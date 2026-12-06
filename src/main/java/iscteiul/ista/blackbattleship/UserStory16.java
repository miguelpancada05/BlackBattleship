package iscteiul.ista.blackbattleship;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class correspondente à User Story 16:
 * Alterar o idioma da interface da Batalha Naval através do menu de definições.
 */
public class UserStory16 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButton = By.cssSelector("button.fc-cta-consent, .fc-cta-consent");
    private final By settingsMenuButtons = By.cssSelector("app-settings-menu button");
    private final By languageDropdownTrigger = By.xpath("//mat-dialog-container//button[contains(.,'English')] | //mat-dialog-container//label[contains(.,'Language')]");
    private final By portugueseOption = By.xpath("//button[contains(.,'Português')] | //*[contains(@class,'mat-mdc-menu-item') and contains(.,'Português')]");
    private final By playVsRobotButtonText = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    /**
     * Construtor da Page Object Class para a User Story 16.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory16(WebDriver driver) {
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
     * Abrir página inicial da Batalha Naval e aceitar o consentimento de cookies caso apareça.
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
     * Definir tamanho da janela do browser.
     *
     * @param width  largura da janela em píxeis
     * @param height altura da janela em píxeis
     */
    public void setBrowserWindowSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
        pause(500);
    }

    /**
     * Abrir menu de configurações clicando no ícone visível da barra superior.
     */
    public void openSettingsMenu() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(settingsMenuButtons));
        List<WebElement> buttons = driver.findElements(settingsMenuButtons);
        for (WebElement btn : buttons) {
            if (btn.isDisplayed() && btn.isEnabled()) {
                btn.click();
                pause(1000);
                return;
            }
        }
        throw new IllegalStateException("Nenhum botão visível do menu de definições foi encontrado.");
    }

    /**
     * Abrir menu de seleção de linguagem.
     */
    public void openLanguageDropdown() {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(languageDropdownTrigger));
        dropdown.click();
        pause(1000);
    }

    /**
     * Selecionar linguagem Português.
     */
    public void selectPortugueseLanguage() {
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(portugueseOption));
        option.click();
        pause(1500);
    }

    /**
     * Obtém o texto atual do botão principal para verificar se o idioma mudou para Português.
     *
     * @return texto visível no botão principal de jogo contra o robô
     */
    public String getPlayVsRobotButtonText() {
        WebElement btnText = wait.until(ExpectedConditions.visibilityOfElementLocated(playVsRobotButtonText));
        pause(500);
        return btnText.getText().trim();
    }
}