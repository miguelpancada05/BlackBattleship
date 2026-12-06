package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import iscteiul.ista.blackbattleship.selenide.pages.UserStory12Page;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

/**
 * Testes Selenide da user story US12 — Enviar mensagens no chat da partida.
 *
 * @author 122652
 */
@Epic("BlackBattleship – papergames.io")
@Feature("US12 - Enviar mensagens no chat")
@Owner("122652")
@DisplayName("US12 (Selenide) - Enviar mensagens no chat da partida")
class UserStory12SelenideTest extends BaseSelenideTest {

    private UserStory12Page page;

    @BeforeEach
    void startGame() {
        page = open(BattleshipSelenidePage.URL, UserStory12Page.class);
        page.declineCookiesIfPresent();
        Allure.step("Configurar tempo ilimitado", () -> page.configureUnlimitedTime());
        Allure.step("Iniciar uma partida contra o robot", () -> page.startGameVsRobot(NICKNAME));
    }

    @Test
    @Story("Chat disponível")
    @Severity(SeverityLevel.NORMAL)
    @Description("Na sala de jogo, a caixa de texto do chat está visível e vazia.")
    @DisplayName("O chat está disponível na sala de jogo")
    void chatIsAvailable() {
        page.chatInput().shouldBe(visible).shouldBe(empty);
    }

    @Test
    @Story("Enviar uma mensagem")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Uma mensagem enviada aparece no chat e a caixa de texto fica vazia.")
    @DisplayName("Uma mensagem enviada aparece no chat")
    void sentMessageAppearsInChat() {
        Allure.step("Enviar a mensagem 'Boa sorte!'", () -> page.sendMessage("Boa sorte!"));

        page.messages().shouldHave(text("Boa sorte!"));
        page.chatInput().shouldBe(empty);
    }

    @Test
    @Story("Enviar várias mensagens")
    @Severity(SeverityLevel.NORMAL)
    @Description("Várias mensagens enviadas aparecem todas no chat.")
    @DisplayName("Várias mensagens aparecem todas no chat")
    void severalMessagesAppearInChat() {
        Allure.step("Enviar duas mensagens", () -> {
            page.sendMessage("Olá robot");
            page.sendMessage("Vou ganhar!");
        });

        page.messages().shouldHave(text("Olá robot")).shouldHave(text("Vou ganhar!"));
    }
}
