package iscteiul.ista.blackbattleship.regrasarmasfrota.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Página-objeto (Page Object + Page Factory do Selenide) da sala de jogo contra o robot.
 *
 * @author 122615
 */
public class GameRoomPage {

    private static final String BIG_MISSILE =
            "//button[contains(@class,'weapon-button') and .//img[@alt='missile']]";

    /** Tabuleiro do jogador. */
    @FindBy(css = "div.current-player app-battleship-board")
    private SelenideElement myBoard;

    /** Título do tabuleiro do jogador ("Your boats"). */
    @FindBy(xpath = "//div[contains(@class,'current-player')]//div[contains(@class,'header')]")
    public SelenideElement myBoardTitle;

    /** Células ocupadas por navios no tabuleiro do jogador. */
    @FindBy(css = "div.current-player div.ship-cell")
    public ElementsCollection myShipCells;

    /** Botão do grande míssil na barra de armas. */
    @FindBy(xpath = BIG_MISSILE)
    public SelenideElement bigMissileButton;

    /** Contador de grandes mísseis disponíveis. */
    @FindBy(xpath = BIG_MISSILE + "/span[contains(@class,'badge')]")
    public SelenideElement bigMissileCount;

    /** Zona do adversário quando é a vez do jogador (sem a classe "disable"). */
    @FindBy(xpath = "//div[contains(@class,'opponent') and not(contains(@class,'disable'))]")
    private SelenideElement opponentAreaActive;

    /** Espera que o tabuleiro do jogador apareça. */
    @Step("Esperar que a sala de jogo abra")
    public void waitUntilLoaded() {
        myBoard.shouldBe(visible, Duration.ofSeconds(20));
        sleep(1000);
    }

    /** Espera (até 60 s) que seja a vez do jogador disparar. */
    @Step("Esperar pela vez do jogador")
    public GameRoomPage waitForMyTurn() {
        opponentAreaActive.shouldBe(visible, Duration.ofSeconds(60));
        return this;
    }

    /** Seleciona o grande míssil na barra de armas. */
    @Step("Selecionar o grande míssil")
    public GameRoomPage selectBigMissile() {
        bigMissileButton.click();
        sleep(1000);
        return this;
    }

    /**
     * Dispara a arma selecionada sobre uma célula do tabuleiro do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    @Step("Disparar sobre a célula ({row}, {column}) do adversário")
    public GameRoomPage fireAt(int row, int column) {
        $("div.opponent app-battleship-board td.cell-" + row + "-" + column)
                .scrollIntoView("{block: 'center'}")
                .click();
        sleep(2000);
        return this;
    }
}
