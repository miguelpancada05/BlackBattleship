package iscteiul.ista.blackbattleship.selenide.tests;

import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

@DisplayName("US3 (Selenide) - Jogar online contra adversario aleatorio")
public class UserStory3SelenideTest extends BaseSelenideTest {

    @Test
    @DisplayName("Iniciar procura de adversario online")
    void testPlayOnline() {
        BattleshipSelenidePage page = open(BattleshipSelenidePage.URL, BattleshipSelenidePage.class);
        page.declineCookiesIfPresent();

        $x("//button[contains(@class,'btn-lg') and contains(.,'Play online')]")
                .shouldBe(visible, Duration.ofSeconds(15))
                .click();

        try {
            $("input[formcontrolname='username']").shouldBe(visible, Duration.ofSeconds(5)).setValue("Jogador122650");
            $x("//button[normalize-space()='Continue']").click();
        } catch (AssertionError ignored) {
        }

        SelenideElement estadoOnline = $x("//*[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'searching') or normalize-space()='Cancel']");
        estadoOnline.shouldBe(visible, Duration.ofSeconds(15));
    }
}