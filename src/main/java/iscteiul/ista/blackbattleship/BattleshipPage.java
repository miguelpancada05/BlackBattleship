package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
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
    /** Mensagem de fim de jogo. */
    protected static final By GAME_OVER = By.xpath("//*[contains(text(),'You won!') or contains(text(),'You lost!')]");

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

    /** @return {@code true} se a partida já tiver terminado ("You won!" ou "You lost!") */
    public boolean isGameOver() {
        return !driver.findElements(GAME_OVER).isEmpty();
    }

    /** Espera (até 60 s) que seja a vez do jogador disparar, ou que a partida termine. */
    public void waitForMyTurn() {
        new WebDriverWait(driver, Duration.ofSeconds(60)).until(d -> {
            if (isGameOver()) {
                return true;
            }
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
        if (isGameOver()) {
            return;
        }
        // centra a célula no ecrã, longe de banners fixos no fundo da página
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", driver.findElement(opponentCell(row, column)));
        // Um clique feito durante a vez do robot é ignorado pelo site: por isso repete-se o clique
        // (com uma pausa) até o tiro ficar registado na célula ou a partida terminar.
        new WebDriverWait(driver, Duration.ofSeconds(60)).until(d -> {
            if (isCellShot(row, column) || isGameOver()) {
                return true;
            }
            WebElement cell = d.findElement(opponentCell(row, column));
            try {
                cell.click();
                Thread.sleep(700);
            } catch (ElementClickInterceptedException e) {
                // um anúncio flutuante está por cima da célula: esconde-se e tenta de novo
                hideFloatingAds();
                hideOverlayOn(cell);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (Exception e) {
                // célula momentaneamente indisponível (animação): tenta de novo
            }
            return isCellShot(row, column) || isGameOver();
        });
        pause();
    }

    /**
     * Esconde o elemento (anúncio, banner) que esteja por cima do centro de um elemento da página,
     * escondendo o seu primeiro antepassado com posição fixa.
     *
     * @param element elemento que deve ficar visível e clicável
     */
    protected void hideOverlayOn(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "var t = arguments[0], r = t.getBoundingClientRect();"
                        + "var el = document.elementFromPoint(r.x + r.width / 2, r.y + r.height / 2);"
                        + "if (!el || t.contains(el)) { return; }"
                        + "var e = el;"
                        + "while (e && e !== document.body) {"
                        + "  var pos = getComputedStyle(e).position;"
                        + "  if (pos === 'fixed' || pos === 'sticky') { e.style.display = 'none'; return; }"
                        + "  e = e.parentElement;"
                        + "}"
                        + "el.style.pointerEvents = 'none';",
                element);
    }

    /**
     * Esconde os anúncios em vídeo que flutuam por cima da página (por exemplo no canto inferior
     * direito), porque intercetam os cliques nas células do tabuleiro e no chat.
     * Esconde o primeiro antepassado com posição fixa de cada vídeo que não pertença ao jogo.
     */
    public void hideFloatingAds() {
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('video').forEach(function (v) {"
                        + "  if (v.closest('app-battleship-board')) { return; }"
                        + "  var e = v;"
                        + "  while (e && e !== document.body) {"
                        + "    var pos = getComputedStyle(e).position;"
                        + "    if (pos === 'fixed' || pos === 'sticky') { e.style.display = 'none'; return; }"
                        + "    e = e.parentElement;"
                        + "  }"
                        + "  v.style.display = 'none';"
                        + "});");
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
