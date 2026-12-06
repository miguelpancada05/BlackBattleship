package iscteiul.ista.blackbattleship.selenide.tests;

import iscteiul.ista.blackbattleship.selenide.pages.BattleshipSelenidePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

@DisplayName("US4 (Selenide) - Criar sala privada (Play with a friend)")
public class UserStory4SelenideTest extends BaseSelenideTest {

    @Test
    @DisplayName("Criar sala privada e verificar janela de convite")
    void testPlayWithFriend() {
        BattleshipSelenidePage page = open(BattleshipSelenidePage.URL, BattleshipSelenidePage.class);
        page.declineCookiesIfPresent();

        $x("//button[contains(@class,'btn-lg') and contains(.,'Play with a friend')]")
                .shouldBe(visible, Duration.ofSeconds(15))
                .click();

        try {
            $("input[formcontrolname='username']").shouldBe(visible, Duration.ofSeconds(5)).setValue("Jogador122650");
            $x("//button[normalize-space()='Continue']").click();
        } catch (AssertionError ignored) {
        }

        $("mat-dialog-container, input[readonly], .opponent app-battleship-board")
                .shouldBe(visible, Duration.ofSeconds(15));
    }
}