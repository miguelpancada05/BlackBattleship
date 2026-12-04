package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object base com as operações comuns às páginas do jogo Battleship do papergames.io
 * (página principal do jogo e sala de jogo contra o robot).
 * <p>
 * As classes {@code UserStory9}, {@code UserStory10}, {@code UserStory11} e {@code UserStory12}
 * estendem esta classe e acrescentam as operações específicas de cada user story.
 * Todos os localizadores CSS/XPath ficam nas Page Object Classes, nunca nas classes de teste.
 *
 * @author 122652
 */
public class BattleshipPage {

    /** Endereço da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Pausa "humana" usada entre ações, em milissegundos. */
    protected static final long HUMAN_PAUSE_MS = 1000;

    // ---------- localizadores comuns ----------
    /** Botão "Do not consent" do diálogo de consentimento de cookies. */
    protected static final By COOKIES_DECLINE = By.cssSelector("button.fc-cta-do-not-consent");
    /** Botão grande "Play vs robot" da página principal do jogo. */
    protected static final By PLAY_VS_ROBOT =
            By.xpath("//button[contains(@class,'btn-lg') and contains(.,'Play vs robot')]");
    /** Engrenagem (definições) dentro do botão "Play vs robot". */
    protected static final By ROBOT_SETTINGS =
            By.xpath("//button[contains(@class,'btn-lg') and contains(.,'Play vs robot')]//button[.//*[@data-icon='gear']]");
    /** Diálogo "Game settings". */
    protected static final By SETTINGS_DIALOG = By.cssSelector("mat-dialog-container");
    /** Botão "Set unlimited time" do diálogo de definições. */
    protected static final By SET_UNLIMITED_TIME = By.xpath("//button[normalize-space()='Set unlimited time']");
    /** Botão "Save settings" do diálogo de definições. */
    protected static final By SAVE_SETTINGS = By.xpath("//button[contains(.,'Save settings')]");
    /** Campo do nickname (diálogo "Who are you?"). */
    protected static final By NICKNAME_INPUT = By.cssSelector("input[formcontrolname='username']");
    /** Botão "Continue" do diálogo do nickname. */
    protected static final By NICKNAME_CONTINUE = By.xpath("//button[normalize-space()='Continue']");
    /** Tabuleiro do adversário (robot). */
    protected static final By OPPONENT_BOARD = By.cssSelector(".opponent app-battleship-board");
    /** Zona do adversário; tem a classe "disable" quando não é a nossa vez de jogar. */
    protected static final By OPPONENT_AREA = By.cssSelector("div.opponent");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * Cria o Page Object.
     *
     * @param driver WebDriver já criado pela classe de teste
     */
    public BattleshipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /** Abre a página principal do jogo Battleship. */
    public void open() {
        driver.get(URL);
    }

    /**
     * Recusa os cookies não essenciais, se o diálogo de consentimento aparecer.
     * Num browser "limpo" (como o aberto pelo Selenium) o diálogo aparece sempre.
     */
    public void declineCookiesIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.elementToBeClickable(COOKIES_DECLINE)).click();
            pause();
        } catch (Exception e) {
            // diálogo não apareceu: segue em frente
        }
    }

    /** Abre o diálogo "Game settings" do modo "Play vs robot" (engrenagem). */
    public void openRobotSettings() {
        wait.until(ExpectedConditions.elementToBeClickable(ROBOT_SETTINGS)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(SETTINGS_DIALOG));
        pause();
    }

    /** Clica em "Set unlimited time" no diálogo de definições. */
    public void setUnlimitedTime() {
        wait.until(ExpectedConditions.elementToBeClickable(SET_UNLIMITED_TIME)).click();
        pause();
    }

    /** Clica em "Save settings" e espera que o diálogo feche. */
    public void saveSettings() {
        wait.until(ExpectedConditions.elementToBeClickable(SAVE_SETTINGS)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(SETTINGS_DIALOG));
        pause();
    }

    /**
     * Configura o modo robot com tempo ilimitado, para que os testes não percam por tempo.
     */
    public void configureUnlimitedTime() {
        openRobotSettings();
        setUnlimitedTime();
        saveSettings();
    }

    /**
     * Inicia uma partida contra o robot. Se o site pedir um nickname, preenche-o.
     *
     * @param nickname nickname a usar caso o diálogo "Who are you?" apareça
     */
    public void startGameVsRobot(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT)).click();
        try {
            WebElement nick = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
            nick.sendKeys(nickname);
            pause();
            driver.findElement(NICKNAME_CONTINUE).click();
        } catch (Exception e) {
            // o site já conhece o nickname: segue em frente
        }
        wait.until(ExpectedConditions.urlContains("/r/"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(OPPONENT_BOARD));
        pause();
    }

    /** @return {@code true} se estiver numa sala de jogo ({@code /en/r/<id>}) */
    public boolean isInGameRoom() {
        return driver.getCurrentUrl().contains("/r/");
    }

    /** Espera (até 60 s) que seja a vez do jogador disparar. */
    public void waitForMyTurn() {
        new WebDriverWait(driver, Duration.ofSeconds(60)).until(d -> {
            List<WebElement> area = d.findElements(OPPONENT_AREA);
            return !area.isEmpty() && !area.get(0).getAttribute("class").contains("disable");
        });
    }

    /**
     * Localizador de uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return localizador CSS da célula
     */
    protected By opponentCell(int row, int column) {
        return By.cssSelector(".opponent app-battleship-board td.cell-" + row + "-" + column);
    }

    /**
     * Indica se uma célula do adversário já foi atingida (tiro na água ou acerto num navio).
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return {@code true} se a célula já tiver recebido um tiro
     */
    public boolean isCellShot(int row, int column) {
        By cell = opponentCell(row, column);
        return !driver.findElements(By.cssSelector(cssOf(cell) + " .no-hit, " + cssOf(cell) + " .hit")).isEmpty();
    }

    /**
     * Dispara sobre uma célula do adversário e espera que o tiro fique registado no tabuleiro.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    public void fireAt(int row, int column) {
        waitForMyTurn();
        // Um clique feito durante a vez do robot é ignorado pelo site: por isso repete-se o clique
        // (com uma pausa) até o tiro ficar registado na célula.
        new WebDriverWait(driver, Duration.ofSeconds(60)).until(d -> {
            if (isCellShot(row, column)) {
                return true;
            }
            try {
                d.findElement(opponentCell(row, column)).click();
                Thread.sleep(700);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (Exception e) {
                // célula momentaneamente indisponível (animação): tenta de novo
            }
            return isCellShot(row, column);
        });
        pause();
    }

    /** Pausa curta para a execução se parecer com a de um utilizador humano. */
    protected void pause() {
        try {
            Thread.sleep(HUMAN_PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static String cssOf(By by) {
        return by.toString().replace("By.cssSelector: ", "");
    }
}
