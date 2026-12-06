package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Page Object base (Selenide) com as operações comuns do jogo Battleship do papergames.io.
 * <p>
 * Os elementos fixos da página são declarados com {@link FindBy} e inicializados pela
 * Page Factory do Selenide ({@code Selenide.open(url, Classe.class)} ou {@code Selenide.page(Classe.class)}).
 * As células do tabuleiro, que dependem da linha e da coluna, são obtidas com {@code $(...)}.
 *
 * @author 122652
 */
public class BattleshipSelenidePage {

    /** Endereço da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Pausa "humana" entre ações, em milissegundos. */
    protected static final long HUMAN_PAUSE_MS = 1000;
    /** Tempo máximo à espera da vez do jogador ou de um tiro ficar registado, antes de recarregar a página. */
    protected static final Duration TURN_WAIT = Duration.ofSeconds(20);

    // ---------- elementos fixos (Page Factory) ----------
    /** Botão "Do not consent" do diálogo de consentimento de cookies. */
    @FindBy(css = "button.fc-cta-do-not-consent")
    protected SelenideElement cookiesDecline;

    /** Botão grande "Play vs robot" da página principal do jogo. */
    @FindBy(xpath = "//button[contains(@class,'btn-lg') and contains(.,'Play vs robot')]")
    protected SelenideElement playVsRobot;

    /** Engrenagem (definições) dentro do botão "Play vs robot". */
    @FindBy(xpath = "//button[contains(@class,'btn-lg') and contains(.,'Play vs robot')]//button[.//*[@data-icon='gear']]")
    protected SelenideElement robotSettings;

    /** Diálogo "Game settings". */
    @FindBy(css = "mat-dialog-container")
    protected SelenideElement settingsDialog;

    /** Botão "Set unlimited time" (só aparece enquanto o tempo não for ilimitado). */
    @FindBy(xpath = "//button[normalize-space()='Set unlimited time']")
    protected SelenideElement setUnlimitedTime;

    /** Botão "Save settings" do diálogo de definições. */
    @FindBy(xpath = "//button[contains(.,'Save settings')]")
    protected SelenideElement saveSettings;

    /** Campo do nickname (diálogo "Who are you?"). */
    @FindBy(css = "input[formcontrolname='username']")
    protected SelenideElement nicknameInput;

    /** Botão "Continue" do diálogo do nickname. */
    @FindBy(xpath = "//button[normalize-space()='Continue']")
    protected SelenideElement nicknameContinue;

    /** Tabuleiro do adversário (robot). */
    @FindBy(css = ".opponent app-battleship-board")
    protected SelenideElement opponentBoard;

    /** Zona do adversário; tem a classe "disable" quando não é a nossa vez de jogar. */
    @FindBy(css = "div.opponent")
    protected SelenideElement opponentArea;

    /** Mensagem de fim de jogo. */
    @FindBy(xpath = "//*[contains(text(),'You won!') or contains(text(),'You lost!')]")
    protected SelenideElement gameOver;

    // ---------- navegação e configuração ----------

    /**
     * Recusa os cookies não essenciais, se o diálogo de consentimento aparecer
     * (num browser "limpo", como o aberto pelo Selenide, aparece sempre).
     */
    public void declineCookiesIfPresent() {
        try {
            cookiesDecline.shouldBe(visible, Duration.ofSeconds(8)).click();
            pause();
        } catch (AssertionError e) {
            // o diálogo não apareceu: segue em frente
        }
    }

    /** Abre o diálogo "Game settings" do modo "Play vs robot" (engrenagem). */
    public void openRobotSettings() {
        robotSettings.shouldBe(visible).click();
        settingsDialog.shouldBe(visible);
        pause();
    }

    /** Clica em "Set unlimited time", se o tempo ainda não for ilimitado. */
    public void setUnlimitedTime() {
        if (setUnlimitedTime.exists()) {
            setUnlimitedTime.click();
            pause();
        }
    }

    /** Clica em "Save settings" e espera que o diálogo feche. */
    public void saveSettings() {
        saveSettings.click();
        settingsDialog.shouldNot(visible);
        pause();
    }

    /** Configura o modo robot com tempo ilimitado, para que os testes não percam por tempo. */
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
        playVsRobot.shouldBe(visible).click();
        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(5)).setValue(nickname);
            pause();
            nicknameContinue.click();
        } catch (AssertionError e) {
            // o site já conhece o nickname: segue em frente
        }
        Selenide.Wait().withTimeout(Duration.ofSeconds(20)).until(d -> isInGameRoom());
        opponentBoard.shouldBe(visible, Duration.ofSeconds(20));
        pause();
    }

    /** @return {@code true} se estiver numa sala de jogo ({@code /en/r/<id>}) */
    public boolean isInGameRoom() {
        return WebDriverRunner.url().contains("/r/");
    }

    /** @return {@code true} se a partida já tiver terminado ("You won!" ou "You lost!") */
    public boolean isGameOver() {
        return gameOver.exists();
    }

    /**
     * Espera que seja a vez do jogador disparar, ou que a partida termine.
     * <p>
     * Às vezes a página do jogo deixa de receber as jogadas do robot e fica parada.
     * Se a vez não chegar em 20 s, a página da sala é recarregada (o jogo continua no
     * servidor) e volta-se a esperar, até 3 vezes.
     */
    public void waitForMyTurn() {
        for (int round = 0; round < 3; round++) {
            try {
                Selenide.Wait().withTimeout(TURN_WAIT)
                        .until(d -> isGameOver() || !opponentArea.has(cssClass("disable")));
                return;
            } catch (TimeoutException e) {
                reloadGameRoom();
            }
        }
        Selenide.Wait().withTimeout(TURN_WAIT)
                .until(d -> isGameOver() || !opponentArea.has(cssClass("disable")));
    }

    /** Recarrega a página da sala de jogo e espera que o tabuleiro do adversário volte a aparecer. */
    protected void reloadGameRoom() {
        Selenide.refresh();
        opponentBoard.shouldBe(visible, Duration.ofSeconds(30));
        pause();
    }

    // ---------- tabuleiro do adversário ----------

    /**
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return seletor CSS de uma célula do tabuleiro do adversário
     */
    protected static String cellCss(int row, int column) {
        return ".opponent app-battleship-board td.cell-" + row + "-" + column;
    }

    /**
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return a célula do tabuleiro do adversário
     */
    public SelenideElement opponentCell(int row, int column) {
        return $(cellCss(row, column));
    }

    /**
     * Indica se uma célula do adversário já recebeu um tiro (na água: {@code .no-hit};
     * num navio: {@code .hit}).
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return {@code true} se a célula já tiver recebido um tiro
     */
    public boolean isCellShot(int row, int column) {
        String css = cellCss(row, column);
        return $(By.cssSelector(css + " .no-hit, " + css + " .hit")).exists();
    }

    /**
     * Dispara sobre uma célula do adversário e espera que o tiro fique registado.
     * Um clique feito durante a vez do robot é ignorado pelo site, por isso repete-se
     * o clique até o tiro aparecer na célula (ou a partida terminar).
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    public void fireAt(int row, int column) {
        for (int round = 0; round < 3; round++) {
            waitForMyTurn();
            if (isGameOver()) {
                return;
            }
            try {
                shootUntilRegistered(row, column);
                pause();
                return;
            } catch (TimeoutException e) {
                // o tiro não ficou registado: a página pode ter parado; recarrega e tenta de novo
                reloadGameRoom();
            }
        }
        throw new AssertionError("O tiro na célula (" + row + ", " + column + ") não ficou registado");
    }

    /**
     * Clica numa célula até o tiro ficar registado (até 20 s). Um clique feito durante a vez
     * do robot é ignorado pelo site, por isso o clique é repetido.
     */
    private void shootUntilRegistered(int row, int column) {
        SelenideElement cell = opponentCell(row, column);
        cell.scrollIntoView("{block: 'center'}");
        int[] attempts = {0};
        Selenide.Wait().withTimeout(TURN_WAIT).until(d -> {
            if (isCellShot(row, column) || isGameOver()) {
                return true;
            }
            attempts[0]++;
            try {
                if (attempts[0] <= 3) {
                    // clique "real" do WebDriver, como o de um utilizador
                    cell.toWebElement().click();
                } else {
                    // vários cliques reais sem efeito: envia o evento de clique diretamente à célula
                    hideFloatingAds();
                    dispatchClick(cell);
                }
            } catch (RuntimeException e) {
                // algo (anúncio, banner, animação) está por cima da célula: esconde os anúncios
                // e envia o evento de clique diretamente à célula
                hideFloatingAds();
                dispatchClick(cell);
            }
            sleep(1500);
            return isCellShot(row, column) || isGameOver();
        });
    }

    /**
     * Envia um evento de clique diretamente a um elemento (como faria o rato), mesmo que
     * outro elemento esteja por cima dele.
     *
     * @param element elemento a clicar
     */
    protected void dispatchClick(SelenideElement element) {
        executeJavaScript("arguments[0].dispatchEvent(new MouseEvent('click',"
                + " {bubbles: true, cancelable: true, view: window}));", element);
    }

    /**
     * Esconde os anúncios em vídeo que flutuam por cima da página, porque intercetam
     * os cliques nas células do tabuleiro e no chat.
     */
    public void hideFloatingAds() {
        executeJavaScript(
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
        sleep(HUMAN_PAUSE_MS);
    }
}
