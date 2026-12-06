package iscteiul.ista.blackbattleship.regrasarmasfrota.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Página-objeto (Page Object + Page Factory do Selenide) da página principal do jogo
 * Battleship do papergames.io.
 *
 * @author 122615
 */
public class BattleshipHomePage {

    /** Endereço da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement cookiesDeclineButton;

    @FindBy(xpath = "//button[contains(@class,'btn-lg') and contains(.,'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    @FindBy(css = "input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    @FindBy(xpath = "//button[normalize-space()='Continue']")
    private SelenideElement nicknameContinueButton;

    /** Título da secção das regras. */
    @FindBy(xpath = "//h2[normalize-space()='Rules of Battleship game online']")
    public SelenideElement rulesTitle;

    /** Primeiro parágrafo das regras. */
    @FindBy(xpath = "//h2[normalize-space()='Rules of Battleship game online']/following-sibling::p[1]")
    public SelenideElement rulesText;

    /** Título da secção das perguntas frequentes. */
    @FindBy(xpath = "//h2[normalize-space()='Frequently asked questions']")
    public SelenideElement faqTitle;

    /**
     * Abre a página principal do jogo e devolve a página-objeto inicializada pelo Page Factory.
     *
     * @return página-objeto da página principal
     */
    @Step("Abrir a página do jogo Battleship")
    public static BattleshipHomePage openPage() {
        open(URL);
        return page(BattleshipHomePage.class);
    }

    /** Recusa os cookies não essenciais, se o diálogo de consentimento aparecer. */
    @Step("Recusar os cookies (se o diálogo aparecer)")
    public BattleshipHomePage declineCookiesIfPresent() {
        try {
            cookiesDeclineButton.shouldBe(visible, Duration.ofSeconds(8)).click();
            sleep(1000);
        } catch (AssertionError | RuntimeException e) {
            // o diálogo não apareceu: segue em frente
        }
        return this;
    }

    /** Faz scroll até à secção das regras. */
    @Step("Fazer scroll até às regras do jogo")
    public BattleshipHomePage scrollToRules() {
        rulesTitle.scrollIntoView("{block: 'center'}");
        sleep(1000);
        return this;
    }

    /** Faz scroll até às perguntas frequentes. */
    @Step("Fazer scroll até às perguntas frequentes")
    public BattleshipHomePage scrollToFaq() {
        faqTitle.scrollIntoView("{block: 'center'}");
        sleep(1000);
        return this;
    }

    /**
     * @param question texto exato da pergunta
     * @return elemento da pergunta na FAQ
     */
    public SelenideElement faqQuestion(String question) {
        return $x("//h3[normalize-space()=\"" + question + "\"]");
    }

    /**
     * @param question texto exato da pergunta
     * @return elemento da resposta (parágrafo a seguir à pergunta)
     */
    public SelenideElement faqAnswer(String question) {
        return $x("//h3[normalize-space()=\"" + question + "\"]/following-sibling::p[1]");
    }

    /**
     * Inicia uma partida contra o robot, preenchendo o nickname se o site o pedir.
     *
     * @param nickname nickname a usar no diálogo "Who are you?"
     * @return página-objeto da sala de jogo
     */
    @Step("Iniciar uma partida contra o robot como {nickname}")
    public GameRoomPage startGameVsRobot(String nickname) {
        playVsRobotButton.shouldBe(enabled).click();
        try {
            nicknameInput.shouldBe(visible, Duration.ofSeconds(5)).setValue(nickname);
            sleep(500);
            nicknameContinueButton.click();
        } catch (AssertionError | RuntimeException e) {
            // o site já conhece o nickname: segue em frente
        }
        webdriver().shouldHave(urlContaining("/r/"), Duration.ofSeconds(20));
        GameRoomPage room = page(GameRoomPage.class);
        room.waitUntilLoaded();
        return room;
    }
}
