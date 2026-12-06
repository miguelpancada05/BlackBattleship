package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Selenide) da user story US14 — Criar torneio de Batalha Naval.
 *
 * @author 129787
 */
public class UserStory14Page extends BattleshipSelenidePage {

    /** Botão "Create tournament" na página principal. */
    @FindBy(css = ".position-relative > .front")
    private SelenideElement createTournamentButton;

    /** Título principal da página de criação/configuração de torneio. */
    @FindBy(css = "h1")
    private SelenideElement tournamentPageHeading;

    /**
     * Clica na opção "Create tournament" a partir do menu principal.
     */
    public void clickCreateTournament() {
        createTournamentButton.shouldBe(visible, Duration.ofSeconds(15)).click();
        pause();
    }

    /**
     * @return {@code true} se a página de criação de torneios estiver visível
     */
    public boolean isTournamentPageDisplayed() {
        return tournamentPageHeading.shouldBe(visible, Duration.ofSeconds(15)).isDisplayed();
    }
}