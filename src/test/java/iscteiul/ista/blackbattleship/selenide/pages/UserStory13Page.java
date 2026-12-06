package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide) da user story US13 — Abandonar ou render-se numa partida contra o robot.
 *
 * @author 129787
 */
public class UserStory13Page extends BattleshipSelenidePage {

    /** Botão "Abort game" dentro da sala de jogo. */
    @FindBy(xpath = "//button[contains(.,'Abort game')]")
    private SelenideElement abortGameButton;

    /** Botão de confirmação dentro do diálogo modal de saída da partida. */
    @FindBy(xpath = "//mat-dialog-container//footer//button[last()] | //mat-dialog-container//button[contains(.,'Abort') or contains(.,'Yes') or contains(.,'Confirm')]")
    private SelenideElement confirmAbortButton;

    /**
     * Clica no botão para abandonar a partida em curso.
     */
    public void clickAbortGame() {
        abortGameButton.shouldBe(visible, Duration.ofSeconds(15)).click();
        settingsDialog.shouldBe(visible, Duration.ofSeconds(10));
        pause();
    }

    /**
     * Confirma a desistência da partida no diálogo de confirmação.
     */
    public void confirmAbortGame() {
        confirmAbortButton.shouldBe(visible, Duration.ofSeconds(15)).click();
        settingsDialog.shouldNot(visible, Duration.ofSeconds(10));
        pause();
    }

    /**
     * @return {@code true} se o utilizador saiu da sala de jogo e regressou ao ecrã principal
     */
    public boolean isHomePageDisplayed() {
        return playVsRobot.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed() && !isInGameRoom();
    }
}